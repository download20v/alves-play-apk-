# ALVES PLAY — player Android nativo

Este módulo adiciona um player Android baseado em AndroidX Media3 (ExoPlayer). O workflow de APK copia as classes para o projeto Capacitor gerado, adiciona as dependências Media3 e registra o plugin Capacitor.

- O app web chama `NativePlayer.play({ url, title })` quando está no Android nativo.
- A reprodução depende do formato, codecs disponíveis no dispositivo, URL e permissões do servidor.
- Este primeiro incremento cobre abertura/reprodução e controles padrão do Media3. Seleção avançada de faixas, legendas externas, PiP, Chromecast e retomada serão implementados e testados em incrementos seguintes.
- Nenhum proxy é criado aqui; URLs HTTP/HTTPS são passadas sem reescrever o protocolo.
