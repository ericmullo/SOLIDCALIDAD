# Aplicación del Principio SRP en Java

## Descripción
Este proyecto aplica el principio Single Responsibility Principle (SRP), perteneciente a los principios SOLID.

## Problema inicial
La clase `UserManager` tenía varias responsabilidades:
- Validar el correo y la contraseña del usuario.
- Guardar los datos del usuario.
- Enviar una notificación de bienvenida.

Esto generaba varias razones para cambiar la misma clase, incumpliendo el principio SRP.

## Solución aplicada
Se dividió el código en clases independientes:

- `UserValidator`: valida el correo y la contraseña.
- `UserRepository`: guarda los datos del usuario.
- `NotificationService`: envía la notificación de bienvenida.
- `UserManager`: coordina el flujo principal para agregar usuarios.
- `Main`: ejecuta el programa.

## Comando de ejecución

```bash
mvn compile exec:java -Dexec.mainClass=srp.Main
```

## Reflexión
El principio SRP permite que cada clase tenga una responsabilidad específica. Esto ayuda a que el código sea más claro, ordenado y fácil de mantener. Además, facilita realizar cambios futuros sin afectar otras partes del sistema.
