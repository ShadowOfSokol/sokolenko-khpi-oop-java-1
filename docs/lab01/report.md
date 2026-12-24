# Звіт з лабораторної роботи № 1

- **Тема:** Робоче середовище, Git і GitHub, компіляція та перший запуск Java-програми
- **Виконав:** Соколенко Єгор Володимрович, КН-1025
- **Викладач:** Савченко Володимир Миколайович
- **Місто:** Харків
- **Рік:** 2026

## Налаштування середовища

| Компонент | Версія |
|---|---|
| ОС | Windows 10 |
| JDK | Oracle JDK 21.0.12.1 LTS |
| Git | 2.39.2.windows.1 |
| Visual Studio Code | <версія> |

- Репозиторій: [URL](https://github.com/ShadowOfSokol/sokolenko-khpi-oop-java-1.git)
- Гілка: `lab01`
- Pull Request: [URL](https://github.com/ShadowOfSokol/sokolenko-khpi-oop-java-1/pull/1)

## Мета

Опанування відтворюваного циклу розроблення Java-програми: налаштування середовища Java SE 21, ручна компіляція і запуск, зіставлення командного рядка з Visual Studio Code, а також публікація результату в окремій гілці навчального репозиторію GitHub через Pull Request.

## Варіант (опис завдання)

- **Варіант:** спільний
- **Завдання:** <повна умова>
- **Вхідні дані:** Системні властивості середовища виконання JVM, що зчитуються за допомогою методу `System.getProperty(String key)`.
- **Очікуваний результат:** Текстовий звіт у консолі, що містить фактичну версію Java, постачальника JDK, назву операційної системи, ім'я поточного користувача та шлях до робочого каталогу процесу.

## Аналіз задачі

- **Припущення:** У системі встановлено повний комплект JDK 21, змінні середовища налаштовані коректно.
- **Обмеження:** Файли `.class`, папки `out/`, `bin/`, службові файли Visual Studio Code не повинні відстежуватися системою контролю версій Git.
- **Граничні випадки:** Невідповідність імені публічного класу та імені файлу, невідповідність шляху до кореневоъ папки, розбіжність між версією JDK у терміналі та налаштуваннями Visual Studio Code.
- **План розв'язання:**
  1. Перевірити версії встановлених інструментів (`java`, `javac`, `git`).
  2. Створити гілку `lab01` від актуальної `main` та налаштувати `.gitignore`.
  3. Написати, скомпілювати вручну в каталог `out/` та запустити `HelloJava.java`.
  4. Дослідити згенерований `.class`-файл утилітою `javap -c`.
  5. Провести експеримент із видаленням крапки з комою для діагностики компілятора `javac`.
  6. Написати, скомпілювати та запустити `EnvironmentReport.java` у терміналі та VS Code.
  7. Виконати сеанс налагодження (breakpoint, перегляд змінних, Step Over) у VS Code.
  8. Зафіксувати зміни комітами, опублікувати гілку `lab01` та виконати Pull Request.

## Структура класів

- **Дерево каталогів:**
  ```text
  sokolenko-khpi-oop-java-1/
  |-- .gitignore
  |-- README.md
  |-- docs/
  |   `-- lab01/
  |       |-- report.md
  |       `-- assets/
  |-- evidence/
  |-- src/
      `-- ua/khpi/oop1/lab01/
          |-- HelloJava.java
          `-- EnvironmentReport.java
  ```
- **Класи:**
  - `HelloJava` — мінімальна Java-програма для перевірки працездатності конвеєра компіляції та запуску.
  - `EnvironmentReport` — основна програма, яка зчитує та виводить параметри поточного середовища виконання JVM і ОС.
- **Вихідні файли:**
  - [HelloJava.java](../../src/ua/khpi/oop1/lab01/HelloJava.java)
  - [EnvironmentReport.java](../../src/ua/khpi/oop1/lab01/EnvironmentReport.java)


## Алгоритми та опис програми

- **Алгоритм:** 
  1. Програма починає виконання зі стандартної точки входу `public static void main(String[] args)`.
  2. У класі `EnvironmentReport` послідовно викликається статичний метод `System.getProperty(...)` для `"java.version"`, `"java.vendor"`, `"os.name"`, `"user.name"` та `"user.dir"`.
  3. Отримані рядкові значення зберігаються у локальних змінних класу `str`.
  4. За допомогою `+` формуємо рядки, які виводимо в консоль за допомогою `System.out.println(...)`.
- **Ключові фрагменти:**
  - Оголошення `package ua.khpi.oop1.lab01;` визначає простір імен і вимагає розміщення файлів у папці `src/ua/khpi/oop1/lab01/`.
  - `public static void main(String[] args)` дозволяє JVM викликати метод напряму на рівні класу.
- **Компіляція і запуск та перегляд байткоду для HelloJava:** 
  ```powershell
  New-Item -ItemType Directory -Force out
  javac -d out src\ua\khpi\oop1\lab01\HelloJava.java
  Get-ChildItem -Recurse out 
  java -cp out ua.khpi.oop1.lab01.HelloJava
  javap -classpath out -c ua.khpi.oop1.lab01.HelloJava
  ```

   - **Результат запуску `HelloJava`:**
    ```text
    Hello, Java!
    ```
    - **Аналіз байткоду (`javap -c`):**
      1. Інструкція `getstatic #7` (звернення до статичного поля `java/lang/System.out`).
      2. Інструкція `ldc #13` (завантаження рядкового літералу `"Hello, Java!"`).
      3. Інструкція `invokevirtual #15` (виклик методу `PrintStream.println`).

  ```powershell
  New-Item -ItemType Directory -Force out
  javac -d out src\ua\khpi\oop1\lab01\EnvironmentReport.java
  java -cp out ua.khpi.oop1.lab01.EnvironmentReport
  Get-ChildItem -Recurse out
  ```
  
   - **Результат запуску `EnvironmentReport`:**
    ```text
    Java version: 21.0.12.1
    Java vendor: Oracle Corporation
    Operating system: Windows 10
    User: Пользователь
    Working directory: C:\OOP\sokolenko-khpi-oop-java-1
    ```


- **Діагностика (контрольована помилка):**
  - **Дія:** Навмисно видалено символ `;` наприкінці рядка `System.out.println("Hello, Java!")` у файлі `HelloJava.java` (рядок 5) та виконано повторну компіляцію командою `javac -d out src\ua\khpi\oop1\lab01\HelloJava.java`.
  - **Повідомлення компілятора:**
    ```text
    src\ua\khpi\oop1\lab01\HelloJava.java:5: error: ';' expected
            System.out.println("Hello, Java!")
                                              ^
    1 error
    ```
  - **Пояснення:** Компілятор `javac` виявив порушення синтаксису під час розбору граматики і точно вказав ім'я файлу (`HelloJava.java`), номер рядка (`5`) та конкретну позицію символом `^` одразу після закриваючої дужки, де очікувалася крапка з комою. 

## Тестування і визначення набору даних

- **Набір даних:** Використано системні ключі властивостей Java SE (`java.version`, `java.vendor`, `os.name`, `user.name`, `user.dir`), які однозначно виводять версію та постачальника JDK, платформу та поточний робочий каталог запуску.
- **Результати:** 

| Перевірка | Очікуваний результат | Фактичний доказ |
|---|---|---|
| `javac -version` | Основна версія 21 | `javac 21.0.12.1` |
| Ручна компіляція | Два `.class`-файли в `out\ua\khpi\oop1\lab01\` | `HelloJava.class`, `EnvironmentReport.class` |
| Ручний запуск | Обидва класи виводять очікуваний текст | `Hello, Java!` та 5 рядків звіту про середовище |
| Помилковий код | Діагностика `javac` із рядком і позицією | `HelloJava.java:5: error: ';' expected` |
| Запуск в IDE | Семантично той самий результат, що і в CLI | VS Code запускає `EnvironmentReport` з версією `21.0.12.1` |
| Налагодження (Debug) | Зупинка на breakpoint, перегляд змінних, Step Over | Змінні `javaVersion`, `javaVendor` видимі на панелі Variables |
| Git ignore | `out/`, `bin/`, `.class`, `.vscode/` не відстежуються | `git check-ignore -v out/ua/khpi/oop1/lab01/HelloJava.class` спрацьовує, `git status` чистий |
| Історія Git | Окрема гілка `lab01` від `main`, змістовні коміти | `git log --oneline --graph --all` показує власну історію комітів |
| GitHub і PR | Гілка `lab01` опублікована, відкрито PR до `main` | `git push -u origin lab01` виконано, Pull Request створено |
| Markdown-звіт | Файл `docs/lab01/report.md` відтворюється на GitHub | Посилання з `README.md`, таблиці, код та зображення коректно відображаються |

- **Налагодження:**
  - **Точка зупину (Breakpoint):** Встановлено `line breakpoint` у файлі `EnvironmentReport.java` на першому рядку виведення (`System.out.println("Java version: " + javaVersion);`).
  - **Значення локальних змінних (панель Variables):** Після зупинки програми в режимі `Debug` зафіксовано значення змінних до їх виведення в консоль:
    - `javaVersion = "21.0.12.1"`
    - `javaVendor = "Oracle Corporation"`
    - `operatingSystem = "Windows 10"`
    - `currentUser = "Пользователь"`
    - `workingDirectory = "C:\\OOP\\sokolenko-khpi-oop-java-1"`
  - **Покрокове виконання (Step Over):** Виконано два кроки **Step Over (`F10`)** — у консолі послідовно з'явилися два рядки (`Java version: 21.0.12.1` та `Java vendor: Oracle Corporation`), тоді як решта рядків ще не виконана. Після натискання **Continue** програма успішно завершилася з кодом `0`.
- **Git-докази:**
  - **Перевірка ігнорування:**
    ```text
    > git check-ignore -v out/ua/khpi/oop1/lab01/HelloJava.class
    .gitignore:1:out/       out/ua/khpi/oop1/lab01/HelloJava.class
    ```
    Це підтверджує, що каталог `out/` та скомпільовані `.class`-файли ігноруються правилами `.gitignore` і не відстежуються системою контролю версій.
  - **Стан робочого дерева:**
    ```text
    > git status
    On branch lab01
    nothing to commit, working tree clean
    ```
  - **Історія комітів та гілок:**
    ```text
    > git log --oneline --decorate --graph --all
    * 563af73 (HEAD -> lab01) Add HelloJava and EnvironmentReport classes
    * 1286bb5 Add to lab01 Markdown report and evidence
    * 888bef2 (origin/main, origin/HEAD, main) Initial commit
    ```

- **Скріншоти виконання та налагодження:**

    ![Результати тестування HelloJava у PowerShell 1/2](assets/HJ-PS-1.png)

    ![Результати тестування HelloJava у PowerShell 2/2](assets/HJ-PS-2.png)

    ![Навмисна помилка у HelloJava](assets/HJ-PS-ER.png)

    ![Результати тестування HelloJava у VS Code](assets/HJ-VS.png)

    ![Результати тестування EnvironmentReport у PowerShell](assets/ER-PS.png)

    ![Результати тестування EnvironmentReport у VS Code з Breakpoint 1/2](assets/ER-VS-1.png)

    ![Результати тестування EnvironmentReport у VS Code з Breakpoint 2/2](assets/ER-VS-2.png)


## Висновки

Під час лабораторної роботи було налаштовано середовище на базі JDK 21, Git та VS Code. Перевірено повний цикл виконання Java-програми: вихідний код із ua.khpi.oop1.lab01 за допомогою компілятора javac перетворюється на байткод, який завантажує та виконує віртуальна машина. Досліджено структуру байткоду через javap, відпрацьовано пошук синтаксичних помилок та налагодження з точкою зупину. Зіставлення CLI та IDE показало, що середовище розробки автоматизує компіляцію, налаштування classpath і запуск. Результати зафіксовано в гілці lab01 на GitHub із відкритим Pull Request до main.
