package defpackage;

import android.content.Context;
import android.content.Intent;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xiv {
    public final Context a;
    public final noe b;
    public final to6 c;
    public final io6 d;
    public final io6 e;

    public xiv(Context context, noe noeVar, to6 to6Var, io6 io6Var, io6 io6Var2) {
        noeVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        io6Var2.getClass();
        this.a = context;
        this.b = noeVar;
        this.c = to6Var;
        this.d = io6Var;
        this.e = io6Var2;
    }

    public final void a(Context context) {
        context.getClass();
        String strB = this.b.b();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("plain/text");
        Context context2 = this.a;
        intent.putExtra("android.intent.extra.EMAIL", new String[]{context2.getResources().getString(R.string.email_address_contact)});
        intent.putExtra("android.intent.extra.SUBJECT", context2.getResources().getString(R.string.email_subject_contact, strB));
        ln1.f0(this.c, this.d, null, new k3v(this, intent, context, null, (byte) 4), 2);
    }
}
