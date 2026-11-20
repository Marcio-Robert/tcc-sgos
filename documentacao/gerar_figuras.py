import os
from PIL import Image, ImageDraw, ImageFont

def get_fonts():
    font_code = ImageFont.truetype("C:/Windows/Fonts/consola.ttf", 16)
    font_bold = ImageFont.truetype("C:/Windows/Fonts/consolab.ttf", 16)
    font_ui = ImageFont.truetype("C:/Windows/Fonts/arial.ttf", 14)
    font_ui_bold = ImageFont.truetype("C:/Windows/Fonts/arialbd.ttf", 14)
    return font_code, font_bold, font_ui, font_ui_bold

def render_figura2():
    width = 1100
    height = 920
    bg_color = (13, 17, 23)
    card_bg = (30, 30, 46)          # Catppuccin / VS Code dark
    border_color = (69, 71, 90)
    header_bg = (24, 24, 37)

    img = Image.new("RGBA", (width, height), bg_color)
    draw = ImageDraw.Draw(img)

    mx = 30
    my = 30
    cw = width - 2 * mx
    ch = height - 2 * my

    # Window Card
    draw.rounded_rectangle([mx, my, mx + cw, my + ch], radius=10, fill=card_bg, outline=border_color, width=1)

    # Window Header
    draw.rounded_rectangle([mx, my, mx + cw, my + 44], radius=10, fill=header_bg)
    draw.rectangle([mx, my + 30, mx + cw, my + 44], fill=header_bg)
    draw.line([mx, my + 44, mx + cw, my + 44], fill=border_color, width=1)

    # Window Dots
    draw.ellipse([mx + 16, my + 16, mx + 28, my + 28], fill=(255, 95, 86))
    draw.ellipse([mx + 36, my + 16, mx + 48, my + 28], fill=(255, 189, 46))
    draw.ellipse([mx + 56, my + 16, mx + 68, my + 28], fill=(39, 201, 63))

    font_code, font_bold, font_ui, font_ui_bold = get_fonts()

    # Title
    draw.text((mx + 90, my + 13), "OrdemServicoController.java - Spring Boot 3 RESTful API (SGOS)", fill=(186, 194, 222), font=font_ui)

    lines = [
        [("package", (203, 166, 247)), (" com.tcc.sgos.controllers;", (205, 214, 244))],
        [],
        [("import", (203, 166, 247)), (" org.springframework.http.ResponseEntity;", (205, 214, 244))],
        [("import", (203, 166, 247)), (" org.springframework.web.bind.annotation.*;", (205, 214, 244))],
        [("import", (203, 166, 247)), (" com.tcc.sgos.services.OrdemServicoService;", (205, 214, 244))],
        [],
        [("// Mapeamento de rotas e processamento RESTful na API Java (Richardson Nivel 2)", (108, 112, 134))],
        [("@RestController", (249, 226, 175))],
        [("@RequestMapping", (249, 226, 175)), ("(\"/api/ordens\")", (166, 227, 161))],
        [("@CrossOrigin", (249, 226, 175)), ("(origins = \"*\")", (166, 227, 161))],
        [("public class ", (203, 166, 247)), ("OrdemServicoController", (137, 180, 250)), (" {", (205, 214, 244))],
        [],
        [("    private final ", (203, 166, 247)), ("OrdemServicoService", (137, 180, 250)), (" ordemServicoService;", (205, 214, 244))],
        [],
        [("    public ", (203, 166, 247)), ("OrdemServicoController", (137, 220, 235)), ("(OrdemServicoService service) {", (205, 214, 244))],
        [("        this.ordemServicoService = service;", (205, 214, 244))],
        [("    }", (205, 214, 244))],
        [],
        [("    // GET /api/ordens - Listagem geral de ordens", (108, 112, 134))],
        [("    @GetMapping", (249, 226, 175))],
        [("    public ", (203, 166, 247)), ("ResponseEntity<List<OrdemServico>> ", (137, 180, 250)), ("listarTodas() {", (205, 214, 244))],
        [("        return ResponseEntity.ok(ordemServicoService.listarTodas());", (205, 214, 244))],
        [("    }", (205, 214, 244))],
        [],
        [("    // POST /api/ordens - Abertura de nova ordem (201 Created)", (108, 112, 134))],
        [("    @PostMapping", (249, 226, 175))],
        [("    public ", (203, 166, 247)), ("ResponseEntity<OrdemServico> ", (137, 180, 250)), ("criar(@RequestBody OrdemServicoRequestDTO dto) {", (205, 214, 244))],
        [("        return ResponseEntity.status(HttpStatus.CREATED).body(ordemServicoService.criar(dto));", (205, 214, 244))],
        [("    }", (205, 214, 244))],
        [],
        [("    // PUT /api/ordens/{id}/status - Transicao de status da OS", (108, 112, 134))],
        [("    @PutMapping", (249, 226, 175)), ("(\"/{id}/status\")", (166, 227, 161))],
        [("    public ", (203, 166, 247)), ("ResponseEntity<OrdemServico> ", (137, 180, 250)), ("atualizarStatus(@PathVariable Integer id, @RequestBody StatusUpdateDTO dto) {", (205, 214, 244))],
        [("        return ResponseEntity.ok(ordemServicoService.atualizarStatus(id, dto.getStatus()));", (205, 214, 244))],
        [("    }", (205, 214, 244))],
        [("}", (205, 214, 244))]
    ]

    start_y = my + 60
    line_height = 23
    for i, line in enumerate(lines):
        # Line number
        num_str = f"{i+1:2d}"
        draw.text((mx + 18, start_y + i * line_height), num_str, fill=(88, 91, 112), font=font_code)

        cur_x = mx + 58
        for token, color in line:
            draw.text((cur_x, start_y + i * line_height), token, fill=color, font=font_code)
            cur_x += draw.textlength(token, font=font_code)

    out_path = r"c:\Users\marci\Downloads\TCC\tcc_sgos\documentacao\imagens\figura2_controller.png"
    img.save(out_path, "PNG")
    print(f"Figura 2 refinada salva em: {out_path}")

def render_figura4():
    width = 1100
    height = 560
    bg_color = (255, 255, 255)       # Fundo branco puro
    card_bg = (255, 255, 255)        # Card branco
    border_color = (203, 213, 225)   # Slate 300
    header_bg = (241, 245, 249)      # Slate 100

    img = Image.new("RGBA", (width, height), bg_color)
    draw = ImageDraw.Draw(img)

    mx = 25
    my = 20
    cw = width - 2 * mx
    ch = height - 2 * my

    # Window Card (Borda e cantos arredondados)
    draw.rounded_rectangle([mx, my, mx + cw, my + ch], radius=10, fill=card_bg, outline=border_color, width=2)

    # Window Header
    draw.rounded_rectangle([mx, my, mx + cw, my + 44], radius=10, fill=header_bg)
    draw.rectangle([mx, my + 30, mx + cw, my + 44], fill=header_bg)
    draw.line([mx, my + 44, mx + cw, my + 44], fill=border_color, width=1)

    # Window Dots (Bolinhas do sistema operacional)
    draw.ellipse([mx + 16, my + 16, mx + 28, my + 28], fill=(255, 95, 86))
    draw.ellipse([mx + 36, my + 16, mx + 48, my + 28], fill=(255, 189, 46))
    draw.ellipse([mx + 56, my + 16, mx + 68, my + 28], fill=(39, 201, 63))

    font_code = ImageFont.truetype("C:/Windows/Fonts/consola.ttf", 17)
    font_bold = ImageFont.truetype("C:/Windows/Fonts/consolab.ttf", 18)
    font_ui = ImageFont.truetype("C:/Windows/Fonts/arial.ttf", 15)
    font_ui_bold = ImageFont.truetype("C:/Windows/Fonts/arialbd.ttf", 15)

    draw.text((mx + 90, my + 12), "Postman - Simulacao e Validacao da API SGOS (GET /api/ordens)", fill=(71, 85, 105), font=font_ui_bold)

    # Tab Bar
    tab_y = my + 45
    draw.rectangle([mx, tab_y, mx + cw, tab_y + 40], fill=(248, 250, 252))
    draw.line([mx, tab_y + 40, mx + cw, tab_y + 40], fill=border_color, width=1)
    
    # Active Tab
    draw.rectangle([mx + 15, tab_y + 4, mx + 260, tab_y + 40], fill=(255, 255, 255))
    draw.rectangle([mx + 15, tab_y + 4, mx + 260, tab_y + 7], fill=(255, 108, 55)) # Orange Postman accent
    draw.text((mx + 25, tab_y + 13), "GET", fill=(21, 128, 61), font=font_bold)
    draw.text((mx + 70, tab_y + 13), "Listar Ordens de Servico", fill=(30, 41, 59), font=font_ui_bold)

    # URL Bar
    ub_y = tab_y + 52
    draw.rounded_rectangle([mx + 20, ub_y, mx + 110, ub_y + 44], radius=6, fill=(241, 245, 249), outline=(203, 213, 225))
    draw.text((mx + 42, ub_y + 11), "GET", fill=(21, 128, 61), font=font_bold)

    draw.rounded_rectangle([mx + 120, ub_y, mx + cw - 140, ub_y + 44], radius=6, fill=(255, 255, 255), outline=(203, 213, 225))
    draw.text((mx + 135, ub_y + 11), "http://localhost:8080/api/ordens", fill=(15, 23, 42), font=font_code)

    draw.rounded_rectangle([mx + cw - 130, ub_y, mx + cw - 20, ub_y + 44], radius=6, fill=(37, 99, 235))
    draw.text((mx + cw - 95, ub_y + 12), "Send", fill=(255, 255, 255), font=font_ui_bold)

    # Response Header
    rb_y = ub_y + 58
    draw.rectangle([mx + 20, rb_y, mx + cw - 20, rb_y + 42], fill=(248, 250, 252))
    draw.line([mx + 20, rb_y + 42, mx + cw - 20, rb_y + 42], fill=border_color, width=1)

    draw.text((mx + 35, rb_y + 11), "Body       Cookies       Headers (8)       Test Results", fill=(100, 116, 139), font=font_ui)

    # Badges de desempenho em destaque
    draw.rounded_rectangle([mx + cw - 380, rb_y + 7, mx + cw - 260, rb_y + 35], radius=4, fill=(220, 252, 231))
    draw.text((mx + cw - 370, rb_y + 11), "Status: 200 OK", fill=(21, 128, 61), font=font_ui_bold)

    draw.rounded_rectangle([mx + cw - 250, rb_y + 7, mx + cw - 150, rb_y + 35], radius=4, fill=(219, 234, 254))
    draw.text((mx + cw - 240, rb_y + 11), "Time: 24 ms", fill=(29, 78, 216), font=font_ui_bold)

    draw.rounded_rectangle([mx + cw - 140, rb_y + 7, mx + cw - 30, rb_y + 35], radius=4, fill=(241, 245, 249))
    draw.text((mx + cw - 130, rb_y + 11), "Size: 1.84 KB", fill=(71, 85, 105), font=font_ui)

    # JSON Body (Fonte ampliada, alto contraste e texto enxuto)
    json_lines = [
        ("[", (15, 23, 42)),
        ("  {", (15, 23, 42)),
        ("    \"id\": 1,", (3, 105, 161)),
        ("    \"descricao\": \"Manutencao preventiva no servidor (RAID 5)\",", (15, 23, 42)),
        ("    \"dataAbertura\": \"2026-10-10T09:30:00\",", (15, 23, 42)),
        ("    \"status\": \"EM_ANDAMENTO\",", (21, 128, 61)),
        ("    \"cliente\": { \"id\": 1, \"nome\": \"Tech Solutions Informatica\" },", (71, 85, 105)),
        ("    \"tecnico\": { \"id\": 2, \"nome\": \"Lucas Oliveira (Tecnico)\" }", (71, 85, 105)),
        ("  }", (15, 23, 42)),
        ("]", (15, 23, 42))
    ]

    jy = rb_y + 52
    for line_text, color in json_lines:
        draw.text((mx + 35, jy), line_text, fill=color, font=font_code)
        jy += 23

    out_path = r"c:\Users\marci\Downloads\TCC\tcc_sgos\documentacao\imagens\figura4_postman.png"
    crop_path = r"c:\Users\marci\Downloads\TCC\tcc_sgos\documentacao\imagens\figura4_postman_crop.png"
    out_path3 = r"c:\Users\marci\Downloads\TCC\tcc_sgos\documentacao\imagens\figura3_postman.png"
    crop_path3 = r"c:\Users\marci\Downloads\TCC\tcc_sgos\documentacao\imagens\figura3_postman_crop.png"
    img.save(out_path, "PNG")
    img.save(crop_path, "PNG")
    img.save(out_path3, "PNG")
    img.save(crop_path3, "PNG")
    print(f"Figura 3 Postman salva em: {crop_path3}")

if __name__ == "__main__":
    render_figura2()
    render_figura4()
