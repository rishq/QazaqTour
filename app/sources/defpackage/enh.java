package defpackage;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class enh extends yol {
    public final u8h r;
    public final egh s;

    public enh(u8h u8hVar, egh eghVar, boolean z) {
        super(z);
        this.r = u8hVar;
        this.s = eghVar;
    }

    @Override // defpackage.yol
    public final Object a(Bundle bundle, String str) {
        bundle.getClass();
        str.getClass();
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        return this.r.b(this.s, string);
    }

    @Override // defpackage.yol
    public final Object f(String str) {
        str.getClass();
        egh eghVar = this.s;
        String strDecode = Uri.decode(str);
        strDecode.getClass();
        return this.r.b(eghVar, strDecode);
    }

    @Override // defpackage.yol
    public final void g(Bundle bundle, String str, Object obj) {
        str.getClass();
        bundle.putString(str, this.r.c(this.s, obj));
    }

    @Override // defpackage.yol
    public final String h(Object obj) {
        String strEncode = Uri.encode(this.r.c(this.s, obj));
        strEncode.getClass();
        return strEncode;
    }
}
