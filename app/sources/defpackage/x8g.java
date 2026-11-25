package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.io.IOException;
import java.io.Serializable;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class x8g implements Serializable {
    public final veg b;
    public final veg c;
    public final veg d;
    public final veg e;

    public x8g(veg vegVar, veg vegVar2, veg vegVar3, veg vegVar4) {
        this.b = vegVar;
        this.c = vegVar2;
        this.d = vegVar3;
        this.e = vegVar4;
    }

    public final reg a(e9g e9gVar, rk5 rk5Var) throws XmlPullParserException, IOException {
        e9gVar.getClass();
        reg regVarA = null;
        if (e9gVar.equals(c9g.b)) {
            wce wceVar = (wce) rk5Var;
            wceVar.F0(571221714);
            veg vegVar = this.b;
            if (vegVar == null) {
                wceVar.F0(571221713);
            } else {
                wceVar.F0(1265352496);
                regVarA = vegVar.a(wceVar);
            }
            wceVar.C();
            wceVar.C();
        } else if (e9gVar.equals(d9g.b)) {
            wce wceVar2 = (wce) rk5Var;
            wceVar2.F0(571280242);
            veg vegVar2 = this.c;
            if (vegVar2 == null) {
                wceVar2.F0(571280241);
            } else {
                wceVar2.F0(1265354384);
                regVarA = vegVar2.a(wceVar2);
            }
            wceVar2.C();
            wceVar2.C();
        } else if (e9gVar.equals(a9g.b)) {
            wce wceVar3 = (wce) rk5Var;
            wceVar3.F0(571338770);
            veg vegVar3 = this.d;
            if (vegVar3 == null) {
                wceVar3.F0(571338769);
            } else {
                wceVar3.F0(1265356272);
                regVarA = vegVar3.a(wceVar3);
            }
            wceVar3.C();
            wceVar3.C();
        } else {
            if (!e9gVar.equals(b9g.b)) {
                wce wceVar4 = (wce) rk5Var;
                wceVar4.F0(1265350986);
                wceVar4.C();
                k530.a();
                return null;
            }
            wce wceVar5 = (wce) rk5Var;
            wceVar5.F0(571409202);
            veg vegVar4 = this.e;
            if (vegVar4 == null) {
                wceVar5.F0(571409201);
            } else {
                wceVar5.F0(1265358544);
                regVarA = vegVar4.a(wceVar5);
            }
            wceVar5.C();
            wceVar5.C();
        }
        if (regVarA != null) {
            wce wceVar6 = (wce) rk5Var;
            wceVar6.F0(165887108);
            wceVar6.C();
            return regVarA;
        }
        wce wceVar7 = (wce) rk5Var;
        wceVar7.F0(165890332);
        reg regVarB0 = jq6.b0(wceVar7, R.drawable.ic_denali_tooling_missing_icon);
        wceVar7.C();
        return regVarB0;
    }
}
