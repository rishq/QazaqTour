package defpackage;

import android.content.Context;
import android.net.Uri;
import com.qazaqtour.qazaqtour.R;
import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qd1 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ qd1(e6l e6lVar, j39 j39Var, Function1 function1, j210 j210Var, boolean z) {
        this.b = (byte) 3;
        this.d = e6lVar;
        this.e = j39Var;
        this.f = function1;
        this.g = j210Var;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String string;
        byte b = this.b;
        boolean z = false;
        boolean z2 = this.c;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                tfg tfgVar = (tfg) obj4;
                Context context = (Context) obj3;
                dhb dhbVar = (dhb) obj2;
                d4y d4yVar = (d4y) obj;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                Iterator it = tfgVar.b.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    l6i l6iVar = (l6i) next;
                    ysb ysbVar = l6iVar.a;
                    nf5 nf5VarO = fhz.o(ysbVar.c, d4yVar);
                    boolean zC = d4yVar.c(l6iVar.a.c);
                    s60 s60Var = ysbVar.b;
                    y60 y60Var = ysbVar.c;
                    context.getClass();
                    tc5 comparableMapIdentifier = j0k.toComparableMapIdentifier(dhbVar != null ? dhbVar.a(y60Var) : null);
                    k70 k70Var = s60Var.f;
                    String str = k70Var != null ? k70Var.f : null;
                    if (mbj.h0(str)) {
                        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                        heg hegVar = heg.c;
                        string = builderBuildUpon.appendQueryParameter(ContentDisposition.Parameters.Size, "small").build().toString();
                    } else {
                        ri1.a.getClass();
                        string = new oeg(ri1.a(context), d6e.j(y60Var.b, "trails/", "/photos/0"), heg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
                    }
                    String str2 = string;
                    str2.getClass();
                    y60 y60Var2 = ysbVar.c;
                    String str3 = s60Var.c;
                    String strJ = mcj.J(ysbVar.a, context);
                    l80 l80VarA = k6i.a(ysbVar.d);
                    cc10 cc10Var = z2 ? q3l.a : ggg.a;
                    Iterator it2 = it;
                    String string2 = context.getString(R.string.list_item_type_separator);
                    if (string2 == null) {
                        string2 = "";
                    }
                    arrayList.add(new wb00(i, y60Var2, comparableMapIdentifier, str3, strJ, fhz.f(l80VarA, context, cc10Var, string2), jq6.B(zti.V(ysbVar), context, ysbVar.h.a), zC, nf5VarO, str2, true, wv7.N(ysbVar.i)));
                    it = it2;
                    i = i2;
                }
                return arrayList;
            case 1:
                huj hujVar = (huj) obj4;
                r3c r3cVar = (r3c) obj3;
                String str4 = (String) obj2;
                w5x w5xVar = (w5x) obj;
                ygb ygbVar = new ygb(hujVar.d, hujVar.e, !r3cVar.n.k(), z2);
                if (hujVar.b && !r3cVar.n.k()) {
                    z = true;
                }
                return new zgb(ygbVar, new xgb(z, (int) hujVar.h), new wgb(((Number) w5xVar.getValue()).intValue(), str4), hujVar.i);
            case 2:
                wvb wvbVar = (wvb) obj3;
                r3c r3cVar2 = (r3c) obj2;
                ugb ugbVar = (ugb) obj;
                if (((huj) obj4).a) {
                    wvbVar.getClass();
                    if (!(wvbVar instanceof uvb) && !r3cVar2.n.k()) {
                        z = true;
                    }
                }
                if (!z2) {
                    ugbVar = sgb.a;
                }
                return new vgb(z, ugbVar);
            case 3:
                return new d6l((e6l) obj4, (j39) obj3, (Function1) obj2, (te1) obj, this.c);
            default:
                dol dolVar = (dol) obj2;
                Function1 function1 = (Function1) obj;
                ((h000) obj4).l.D6();
                kmd.a((kmd) obj3);
                if (z2) {
                    dolVar.e();
                } else {
                    function1.invoke(mpz.a);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ qd1(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = z;
        this.g = obj4;
    }

    public /* synthetic */ qd1(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = z;
        this.f = obj3;
        this.g = obj4;
    }
}
