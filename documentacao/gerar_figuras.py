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
    height = 840
    bg_color = (13, 17, 23)
    card_bg = (24, 26, 31)
    border_color = (48, 54, 61)
    header_bg = (33, 37, 43)

    img = Image.new("RGBA", (width, height), bg_color)
    draw = ImageDraw.Draw(img)

    mx = 30
    my = 30
    cw = width - 2 * mx
    ch = height - 2 * my

    draw.rounded_rectangle([mx, my, mx + cw, my + ch], radius=10, fill=card_bg, outline=border_color, width=1)

    # Window Header
    draw.rounded_rectangle([mx, my, mx + cw, my + 44], radius=10, fill=header_bg)
    draw.rectangle([mx, my + 30, mx + cw, my + 44], fill=header_bg)
    draw.line([mx, my + 44, mx + cw, my + 44], fill=border_color, width=1)

    draw.ellipse([mx + 16, my + 16, mx + 28, my + 28], fill=(255, 95, 86))
    draw.ellipse([mx + 36, my + 16, mx + 48, my + 28], fill=(255, 189, 46))
    draw.ellipse([mx + 56, my + 16, mx + 68, my + 28], fill=(39, 201, 63))

    font_code, font_bold, font_ui, font_ui_bold = get_fonts()

    draw.text((mx + 90, my + 13), "Postman - SGOS REST API Simulation Environment (Interoperability Test)", fill=(171, 178, 191), font=font_ui)

    # Tab Bar
    tab_y = my + 45
    draw.rectangle([mx, tab_y, mx + cw, tab_y + 36], fill=(30, 34, 42))
    draw.line([mx, tab_y + 36, mx + cw, tab_y + 36], fill=border_color, width=1)
    # Active Tab
    draw.rectangle([mx + 15, tab_y + 4, mx + 240, tab_y + 36], fill=card_bg)
    draw.rectangle([mx + 15, tab_y + 4, mx + 240, tab_y + 6], fill=(255, 108, 55)) # Orange Postman accent
    draw.text((mx + 25, tab_y + 12), "GET", fill=(12, 187, 82), font=font_bold)
    draw.text((mx + 65, tab_y + 12), "Listar Ordens de Servico", fill=(205, 214, 244), font=font_ui)

    # URL Bar
    ub_y = tab_y + 48
    draw.rounded_rectangle([mx + 20, ub_y, mx + 100, ub_y + 38], radius=6, fill=(33, 37, 43), outline=(75, 82, 99))
    draw.text((mx + 38, ub_y + 10), "GET", fill=(12, 187, 82), font=font_bold)

    draw.rounded_rectangle([mx + 110, ub_y, mx + cw - 130, ub_y + 38], radius=6, fill=(33, 37, 43), outline=(75, 82, 99))
    draw.text((mx + 125, ub_y + 10), "http://localhost:8080/api/ordens", fill=(220, 223, 228), font=font_code)

    draw.rounded_rectangle([mx + cw - 120, ub_y, mx + cw - 20, ub_y + 38], radius=6, fill=(9, 123, 237))
    draw.text((mx + cw - 90, ub_y + 10), "Send", fill=(255, 255, 255), font=font_ui_bold)

    # Response Header
    rb_y = ub_y + 55
    draw.rectangle([mx + 20, rb_y, mx + cw - 20, rb_y + 40], fill=(30, 34, 42))
    draw.line([mx + 20, rb_y + 40, mx + cw - 20, rb_y + 40], fill=border_color, width=1)

    draw.text((mx + 35, rb_y + 11), "Body     Cookies     Headers (8)     Test Results", fill=(171, 178, 191), font=font_ui)
    draw.text((mx + cw - 360, rb_y + 11), "Status: 200 OK", fill=(12, 187, 82), font=font_bold)
    draw.text((mx + cw - 210, rb_y + 11), "Time: 24 ms", fill=(152, 195, 121), font=font_ui)
    draw.text((mx + cw - 110, rb_y + 11), "Size: 1.84 KB", fill=(152, 195, 121), font=font_ui)

    # JSON Body
    json_lines = [
        "[",
        "  {",
        "    \"id\": 1,",
        "    \"descricao\": \"Manutencao preventiva no servidor de arquivos principal e verificacao do volume RAID 5.\",",
        "    \"dataAbertura\": \"2026-10-10T09:30:00\",",
        "    \"status\": \"EM_ANDAMENTO\",",
        "    \"cliente\": {",
        "      \"id\": 1,",
        "      \"nome\": \"Tech Solutions Informatica Ltda\",",
        "      \"telefone\": \"(11) 98765-4321\",",
        "      \"endereco\": \"Av. Paulista, 1000 - Bela Vista, Sao Paulo - SP\"",
        "    },",
        "    \"tecnico\": {",
        "      \"id\": 2,",
        "      \"nome\": \"Lucas Oliveira (Tecnico)\",",
        "      \"email\": \"lucas.tecnico@sgos.com.br\",",
        "      \"perfil\": \"TECNICO\"",
        "    }",
        "  },",
        "  {",
        "    \"id\": 2,",
        "    \"descricao\": \"Substituicao de placa-mae e fonte na estacao de trabalho da triagem medica.\",",
        "    \"dataAbertura\": \"2026-10-11T11:15:00\",",
        "    \"status\": \"EM_ANDAMENTO\",",
        "    \"cliente\": { \"id\": 2, \"nome\": \"Hospital Santa Clara\", \"telefone\": \"(11) 97654-3210\" },",
        "    \"tecnico\": { \"id\": 3, \"nome\": \"Mariana Costa (Tecnica)\", \"perfil\": \"TECNICO\" }",
        "  }",
        "]"
    ]

    jy = rb_y + 55
    for line in json_lines:
        draw.text((mx + 35, jy), line, fill=(205, 214, 244), font=font_code)
        jy += 22

    out_path = r"c:\Users\marci\Downloads\TCC\tcc_sgos\documentacao\imagens\figura4_postman.png"
    img.save(out_path, "PNG")
    print(f"Figura 4 refinada salva em: {out_path}")

if __name__ == "__main__":
    render_figura2()
    render_figura4()
