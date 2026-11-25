package defpackage;

import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bz5 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bz5(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                String str = (String) obj;
                String str2 = ((gdq) obj2).a;
                str.getClass();
                str2.getClass();
                nz5 nz5Var = (nz5) obj3;
                ln1.f0(a930.G(nz5Var), null, null, new az5(nz5Var, str, str2, null, (byte) 0), 3);
                break;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Number) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    jiz.a((o7l) obj3, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 2:
                String str3 = (String) obj;
                String str4 = ((gdq) obj2).a;
                str3.getClass();
                str4.getClass();
                ((blv) obj3).k.b(new xkv(str3, str4));
                break;
            default:
                Uri uri = (Uri) obj;
                uri.getClass();
                ((String) obj2).getClass();
                String string = uri.toString();
                string.getClass();
                ((ea1) obj3).a(string);
                break;
        }
        return Unit.a;
    }
}
