package com.alvesplay.iptv;

import android.content.Intent;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import org.json.JSONObject;

@CapacitorPlugin(name = "NativePlayer")
public class NativePlayerPlugin extends Plugin {
  @PluginMethod
  public void play(PluginCall call) {
    String url = call.getString("url");
    if (url == null || !(url.startsWith("http://") || url.startsWith("https://"))) {
      call.reject("Endereço de vídeo inválido.");
      return;
    }
    Intent intent = new Intent(getContext(), NativePlayerActivity.class);
    intent.putExtra("url", url);
    intent.putExtra("title", call.getString("title", "ALVES PLAY"));
    getActivity().runOnUiThread(() -> {
      try {
        getActivity().startActivity(intent);
        call.resolve();
      } catch (Exception e) {
        call.reject("Não foi possível abrir o player nativo.", e);
      }
    });
  }
}
