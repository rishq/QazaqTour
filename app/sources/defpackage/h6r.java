package defpackage;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.service.privacy.a;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h6r implements y3e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ h6r(b7r b7rVar, int i, w7r w7rVar, uhl uhlVar) {
        this.d = b7rVar;
        this.c = i;
        this.e = w7rVar;
        this.f = uhlVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        boolean z;
        String strB0;
        String quantityString;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                b7r b7rVar = (b7r) obj6;
                w7r w7rVar = (w7r) obj5;
                uhl uhlVar = (uhl) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    a aVar = (a) uhlVar.getValue();
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new hip(uhlVar, (byte) 6);
                        wceVar.R0(objO0);
                    }
                    fti.s(b7rVar, aVar, (Function1) objO0, wceVar, 384);
                    if (this.c < iz4.i(w7rVar.b)) {
                        wceVar.F0(2128473775);
                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(2128563706);
                        zfx.b.getClass();
                        jwo.t(l7lVar, y29.E, wceVar, false);
                    }
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                h020 h020Var = (h020) obj6;
                hiu hiuVar = (hiu) obj5;
                Function1 function1 = (Function1) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
                    long j = hiuVar.a;
                    h020Var.getClass();
                    context.getClass();
                    long j2 = h020Var.a;
                    long j3 = h020Var.b;
                    Resources resources = context.getResources();
                    resources.getClass();
                    String string = h020Var.b() == 1000 ? resources.getString(R.string.system_list_favorites) : h020Var.getName();
                    string.getClass();
                    long j4 = h020Var.a;
                    if (j4 <= 0 || h020Var.f == s320.BuiltIn) {
                        str = null;
                    } else {
                        ri1.a.getClass();
                        str = ri1.a(context) + "lists/" + j4 + "/profile_photo?user_id=" + j + "&size=icon&show_placeholder=no&key=" + z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
                    }
                    boolean z2 = h020Var.k;
                    s320 s320Var = h020Var.f;
                    Resources resources2 = context.getResources();
                    resources2.getClass();
                    Map map = h020Var.j;
                    if (map.isEmpty()) {
                        strB0 = resources2.getQuantityString(R.plurals.list_item_trail_count, 0, 0);
                        strB0.getClass();
                        z = z2;
                    } else {
                        ArrayList arrayList = new ArrayList(map.size());
                        for (Map.Entry entry : map.entrySet()) {
                            int i = v320.a[((x120) entry.getKey()).ordinal()];
                            if (i == 1) {
                                z2 = z2;
                                quantityString = resources2.getQuantityString(R.plurals.list_item_trail_count, ((Number) entry.getValue()).intValue(), entry.getValue());
                            } else if (i == 2) {
                                quantityString = resources2.getQuantityString(R.plurals.list_item_map_count, ((Number) entry.getValue()).intValue(), entry.getValue());
                            } else {
                                if (i != 3) {
                                    k530.a();
                                    return null;
                                }
                                quantityString = resources2.getQuantityString(R.plurals.list_item_recording_count, ((Number) entry.getValue()).intValue(), entry.getValue());
                            }
                            arrayList.add(quantityString);
                            z2 = z2;
                        }
                        z = z2;
                        String string2 = resources2.getString(R.string.list_item_type_separator);
                        string2.getClass();
                        strB0 = CollectionsKt.b0(arrayList, string2, null, null, null, 62);
                    }
                    u320 u320Var = new u320(j2, j3, string, str, z, s320Var, strB0, h020Var.i);
                    int i2 = this.c;
                    boolean zF = wceVar2.f(i2);
                    Object objO1 = wceVar2.o0();
                    if (zF || objO1 == pk5Var) {
                        objO1 = new ng2(i2, (byte) 16);
                        wceVar2.R0(objO1);
                    }
                    x2j.u(u320Var, i2, function1, yhv.c(l7lVar, false, (Function1) objO1), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ h6r(h020 h020Var, hiu hiuVar, int i, Function1 function1) {
        this.d = h020Var;
        this.e = hiuVar;
        this.c = i;
        this.f = function1;
    }
}
