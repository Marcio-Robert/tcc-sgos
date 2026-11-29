FROM php:8.2-apache

# Copia os arquivos do frontend PHP desacoplado
COPY . /var/www/html/

# Ajusta dinamicamente a porta do Apache para $PORT (Render injeta PORT em runtime)
EXPOSE 8000

CMD ["sh", "-c", "sed -i \"s/80/${PORT:-8000}/g\" /etc/apache2/sites-available/000-default.conf /etc/apache2/ports.conf && exec apache2-foreground"]
