# CARGA TRUCK 2.42-beta
Proyecto WebView de pruebas. Mismo HTML autocontenido que index.html en la raíz.
- applicationId: com.andobas.camiones. Mantener firma original.
- versionCode 242, versionName 2.42-beta. Verificar que el código supere el último publicado.
- Java 17, Gradle 8.9, SDK 35, minSdk 23.
- El permiso VIBRATE y el puente CargoHaptics se incorporan en Android; copiar también MainActivity.java y AndroidManifest.xml, no solamente el index.
- No compilado ni probado en dispositivo en este entorno. No se generó APK ni AAB.
- Google Play Games, Billing, AdMob, autenticación y servidor todavía requieren configuración y validación reales. Consultar PENDIENTES_E_INSTRUCCIONES.md.
- V2.42: permite extender la ventana a la zona de la cámara y notifica la altura segura al HTML; incorpora vibración de descarga y compra. Verificar en Android real.
