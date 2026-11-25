package defpackage;

import com.alltrails.alltrails.StartActivity;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ntv {
    public final thc a;
    public final fuv b;
    public final ofy c;
    public final io6 d;
    public final to6 e;

    public ntv(thc thcVar, fuv fuvVar, ofy ofyVar, io6 io6Var, to6 to6Var) {
        thcVar.getClass();
        fuvVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        to6Var.getClass();
        this.a = thcVar;
        this.b = fuvVar;
        this.c = ofyVar;
        this.d = io6Var;
        this.e = to6Var;
    }

    public static void a(ntv ntvVar, StartActivity startActivity) {
        kqv kqvVar = new kqv((byte) 15);
        ntvVar.getClass();
        startActivity.getClass();
        nn3.Companion.getClass();
        boolean z = mn3.a() == nn3.Prod;
        ofy ofyVar = ntvVar.c;
        if (z) {
            tfj.i(ofyVar.a(), "SetAutomationDefaultsUseCase", "Cannot set defaults in a production build. Current environment: " + mn3.a(), null, 12);
            return;
        }
        tfj.i(ofyVar.a(), "SetAutomationDefaultsUseCase", "Begin setting defaults", null, 12);
        ArrayList arrayList = f5b.a;
        wra entries = ggc.getEntries();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : entries) {
            if (((ggc) obj).getDebuggable()) {
                arrayList2.add(obj);
            }
        }
        ln1.f0(ntvVar.e, null, null, new wxo((Object) arrayList, (Object) arrayList2, (Object) ntvVar, (Object) kqvVar, (Continuation) null, (byte) 11), 3);
    }
}
