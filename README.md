# Об’єктно-орієнтоване програмування (Java). Частина 1

Навчальний репозиторій для лабораторних робіт з дисципліни «Об’єктно-Орієнтоване програмування (Java). Частина 1. Основи програмування мовою Java» (НТУ «ХПІ»).

## Лабораторна робота № 1: Робоче середовище, Git і GitHub, компіляція та перший запуск Java-програми

- [Звіт](docs/lab01/report.md)

### Команди ручної компіляції та запуску (Windows PowerShell)
                                                                                
1. Створення каталогу для скомпільованих файлів:
   ```powershell
   New-Item -ItemType Directory -Force out
   ```

2. Компіляція вихідних файлів:
   ```powershell
   javac -d out src\ua\khpi\oop1\lab01\HelloJava.java src\ua\khpi\oop1\lab01\EnvironmentReport.java
   ```

3. Запуск програм:
   ```powershell
   java -cp out ua.khpi.oop1.lab01.HelloJava
   java -cp out ua.khpi.oop1.lab01.EnvironmentReport
   ```
