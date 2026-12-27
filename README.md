# CARGA TRUCK 2.43-beta
Proyecto WebView de pruebas. Mismo HTML autocontenido que index.html en la raíz.
- applicationId: com.andobas.camiones. Mantener firma original.
- versionCode 243, versionName 2.43-beta. Verificar que el código supere el último publicado.
- Java 17, Gradle 8.9, SDK 35, minSdk 23.
- El permiso VIBRATE y el puente CargoHaptics se incorporan en Android; copiar también MainActivity.java y AndroidManifest.xml, no solamente el index.
- No compilado ni probado en dispositivo en este entorno. No se generó APK ni AAB.
- Google Play Games, Billing, AdMob, autenticación y servidor todavía requieren configuración y validación reales. Consultar PENDIENTES_E_INSTRUCCIONES.md.
- V2.42: permite extender la ventana a la zona de la cámara y notifica la altura segura al HTML; incorpora vibración de descarga y compra. Verificar en Android real.

- V2.43: pulsación táctil de 65 ms, descarga automática de 55 ms, amplitud nativa 220 cuando está soportada, y secuencia de victoria al abrir la felicitación. La vibración de camión completo se conserva. Probar con el hardware del teléfono; reemplazar MainActivity.java además del HTML.
