package defpackage;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class or60 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public /* synthetic */ uq60 a;

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        uq60 uq60Var = this.a;
        uq60Var.getClass();
        if ("IABTCF_TCString".equals(str)) {
            uq60Var.j().p.b("IABTCF_TCString change picked up in listener.");
            is60 is60Var = uq60Var.w;
            cn1.x(is60Var);
            is60Var.b(500L);
        }
    }
}
