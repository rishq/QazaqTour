package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v4w implements m7v {
    public static final v4w a = new v4w();
    public static final y2z b = y2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_settings;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("SharedPreferences", "Shared Preferences", "Prefs", "Keys", "Clear key", "Storage");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(z4w z4wVar, rk5 rk5Var, int i) {
        pk5 pk5Var;
        Function1 function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1516501997);
        byte b2 = 2;
        int i2 = (wceVar.j(z4wVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            b5w b5wVar = (b5w) ut3.d0(z4wVar.e, wceVar, 0).getValue();
            int i3 = i2 & 14;
            boolean z = i3 == 4 || wceVar.j(z4wVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                pk5Var = pk5Var2;
                esu esuVar = new esu(1, z4wVar, z4w.class, "onSearchQueryChanged", "onSearchQueryChanged(Ljava/lang/String;)V", 0, (byte) 15);
                wceVar.R0(esuVar);
                objO0 = esuVar;
            } else {
                pk5Var = pk5Var2;
            }
            Function1 function2 = (Function1) ((dfh) objO0);
            boolean z2 = i3 == 4 || wceVar.j(z4wVar);
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                function1 = function2;
                esu esuVar2 = new esu(1, z4wVar, z4w.class, "onClearKey", "onClearKey(Ljava/lang/String;)V", 0, (byte) 16);
                wceVar.R0(esuVar2);
                objO1 = esuVar2;
            } else {
                function1 = function2;
            }
            waj.v(b5wVar, function1, (Function1) ((dfh) objO1), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(this, z4wVar, i, b2);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "SharedPrefs Toolbox";
    }
}
