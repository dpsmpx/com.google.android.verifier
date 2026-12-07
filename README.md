# com.google.android.verifier — unofficial empty app

## English

### Purpose

This project is an unofficial, minimal Android placeholder with the application ID `com.google.android.verifier`.

Its intended purpose is to occupy the package name after a user has removed Google's developer verification application, in an attempt to prevent Android or Google from automatically reinstalling it when installing apps from unknown sources.

The project is primarily intended for developers who want to test their own fresh Android builds without unnecessary interruptions, including the reported 24-hour waiting period associated with developer verification.

This is an experimental placeholder, not a verification service. Its effectiveness in preventing reinstallation or avoiding waiting periods has not been established.

### Installation prerequisite

The original Google package must be absent before attempting to install this placeholder. Merely disabling an existing package is not equivalent to uninstalling it. Shizuku and Canta are third-party Android package-management tools; removing system security components can affect device security and functionality. Removal for the current user does not necessarily remove the system package or resolve signing conflicts. Installation is not guaranteed.

### Package compatibility

Android may report `INSTALL_FAILED_UPDATE_INCOMPATIBLE` when an ordinary APK update has an incompatible signing certificate. This is a package-manager compatibility check, not proof that the original Google component cannot be restored or that developer verification is disabled. A higher versionCode does not grant additional privileges or guarantee protection against system-managed installation.

For testing your own applications, Android's documented ADB installation workflow is an alternative to developer verification waiting periods.

### What the app does

- Displays the message: "It's not verifier, it's just an empty app, not by Google".
- Requests no permissions and performs no network or background operations.
- Uses no third-party runtime libraries.

### Limitations and disclaimer

There is no guarantee that Android or Google will not install, restore, replace or otherwise deploy the original verification application. Android may reject installation when an existing package has a different signing certificate. System behavior may change at any time.

This project is independent and is not affiliated with, endorsed by, or developed by Google. It does not provide developer verification or any guarantee of security, compatibility or successful installation. Use at your own risk.

### Downloads and source

- [Releases](https://github.com/dpsmpx/com.google.android.verifier/releases)
- [GitHub Actions](https://github.com/dpsmpx/com.google.android.verifier/actions)

### Video Guide to uninstall Google com.google.android.verifier

- [YouTube](https://youtube.com/shorts/grglCkoZbUM?is=f2m3KbGdfs50vSSC)

### License

Licensed under [0BSD](LICENSE). Anyone may use, copy, modify, fork, redistribute or sell this software, including for commercial purposes, without an attribution requirement. The software is provided as is, without warranties.

---

## Русский

### Назначение

Это неофициальное минимальное приложение-заглушка для Android с идентификатором `com.google.android.verifier`.

Цель проекта — занять имя пакета после удаления пользователем приложения Google для проверки разработчиков, в попытке предотвратить его автоматическую повторную установку Android или Google при установке приложений из неизвестных источников.

Проект предназначен в первую очередь для удобства разработчиков, тестирующих свежие сборки собственных приложений, в том числе желающих избежать 24-часового ожидания, связанного с проверкой разработчика.

Это экспериментальная заглушка, а не сервис проверки. Возможность предотвратить повторную установку оригинального приложения или исключить ожидание не подтверждена.

### Предварительное условие установки

Перед попыткой установки заглушки оригинальный пакет Google должен отсутствовать. Простое отключение пакета не равнозначно его удалению. Shizuku и Canta — сторонние инструменты управления пакетами Android. Удаление системных компонентов безопасности может повлиять на защищённость и работоспособность устройства. Удаление пакета для текущего пользователя не обязательно удаляет системный пакет или устраняет конфликт подписей. Установка не гарантируется.

### Совместимость пакетов

При обычном обновлении APK с несовместимым сертификатом подписи Android может вернуть ошибку `INSTALL_FAILED_UPDATE_INCOMPATIBLE`. Это проверка совместимости пакетов, а не доказательство невозможности восстановления оригинального компонента Google или отключения проверки разработчиков. Повышенный versionCode не предоставляет дополнительных полномочий и не гарантирует защиту от системной установки.

Для тестирования собственных приложений можно использовать документированный механизм установки через ADB без ожидания проверки разработчика.

### Функциональность

- Выводит текст: "It's not verifier, it's just an empty app, not by Google".
- Не запрашивает разрешений, не использует интернет и не выполняет фоновых операций.
- Не содержит сторонних библиотек времени выполнения.

### Ограничения и отказ от гарантий

Нет никаких гарантий, что Android или Google не смогут установить, восстановить или заменить заглушку оригинальным приложением. Android может отказать в установке при несовпадении подписей пакетов. Поведение системы может измениться в любой момент.

Проект не связан с Google, не разработан и не одобрен этой компанией. Приложение не выполняет проверку разработчиков и не гарантирует безопасность, совместимость или успешную установку. Используйте на свой страх и риск.

### Скачать

- [Релизы](https://github.com/dpsmpx/com.google.android.verifier/releases)
- [Сборки GitHub Actions](https://github.com/dpsmpx/com.google.android.verifier/actions)

### Видео инструкция как удалить стандартное приложение от Google
- [YouTube](https://youtube.com/shorts/grglCkoZbUM?is=f2m3KbGdfs50vSSC)

### Лицензия

Проект распространяется под лицензией [0BSD](LICENSE). Любой желающий может свободно использовать, копировать, изменять, форкать, распространять и продавать приложение, в том числе в коммерческих целях, без обязательного указания авторства. Программное обеспечение предоставляется «как есть», без каких-либо гарантий.
