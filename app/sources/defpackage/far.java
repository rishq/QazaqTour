package defpackage;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class far {
    public final d03 a;
    public final ofy b;

    public far(d03 d03Var, ofy ofyVar) {
        d03Var.getClass();
        ofyVar.getClass();
        this.a = d03Var;
        this.b = ofyVar;
    }

    public static kbt a(far farVar, mvg mvgVar, n6t n6tVar) {
        n6t n6tVar2;
        farVar.getClass();
        mvgVar.getClass();
        n6tVar.getClass();
        try {
            n6tVar2 = n6tVar;
            try {
                return ((w1s) mvgVar).b(n6tVar2);
            } catch (IOException e) {
                e = e;
                tfj.i(farVar.b.a(), "IOExceptionHandlingProceed", "Request Chain Failed - " + e, luv.b(pfj.a), 4);
                if (yqk.y(e)) {
                    farVar.a.a(e instanceof UnknownHostException ? nxm.HostName : nxm.Connection);
                }
                int i = e instanceof SocketTimeoutException ? 556 : 555;
                ArrayList arrayList = new ArrayList(20);
                aor aorVar = aor.HTTP_1_1;
                aorVar.getClass();
                String strL = rr4.l("IOException: ", e.getMessage());
                obt obtVar = pbt.Companion;
                Pattern pattern = usk.e;
                usk uskVarS = eo1.s("text/fake");
                obtVar.getClass();
                return new kbt(n6tVar2, aorVar, strL, i, null, new vkf((String[]) arrayList.toArray(new String[0])), obt.a("", uskVarS), null, null, null, 0L, 0L, null);
            }
        } catch (IOException e2) {
            e = e2;
            n6tVar2 = n6tVar;
        }
    }
}
