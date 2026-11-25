package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.text.Html;
import android.text.Spanned;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class cpy {
    public final gk5 a(Context context, zw8 zw8Var) {
        context.getClass();
        if (zw8Var == null) {
            zw8Var = new zw8();
        }
        if (this instanceof apy) {
            return new fk5(((apy) this).a.toString());
        }
        if (this instanceof bpy) {
            String string = context.getString(((bpy) this).a);
            string.getClass();
            return new fk5(string);
        }
        if (this instanceof uoy) {
            uoy uoyVar = (uoy) this;
            cpy[] cpyVarArrD = uoyVar.d();
            ArrayList arrayList = new ArrayList(cpyVarArrD.length);
            for (cpy cpyVar : cpyVarArrD) {
                arrayList.add(cpyVar.a(context, new zw8()));
            }
            gk5[] gk5VarArr = (gk5[]) arrayList.toArray(new gk5[0]);
            String string2 = context.getString(uoyVar.e(), Arrays.copyOf(gk5VarArr, gk5VarArr.length));
            string2.getClass();
            return new fk5(string2);
        }
        if (this instanceof yoy) {
            yoy yoyVar = (yoy) this;
            String quantityString = context.getResources().getQuantityString(yoyVar.e(), yoyVar.d());
            quantityString.getClass();
            return new fk5(quantityString);
        }
        if (this instanceof zoy) {
            zoy zoyVar = (zoy) this;
            cpy[] cpyVarArrD2 = zoyVar.d();
            ArrayList arrayList2 = new ArrayList(cpyVarArrD2.length);
            for (cpy cpyVar2 : cpyVarArrD2) {
                arrayList2.add(cpyVar2.a(context, new zw8()));
            }
            gk5[] gk5VarArr2 = (gk5[]) arrayList2.toArray(new gk5[0]);
            String quantityString2 = context.getResources().getQuantityString(zoyVar.f(), zoyVar.e(), Arrays.copyOf(gk5VarArr2, gk5VarArr2.length));
            quantityString2.getClass();
            return new fk5(quantityString2);
        }
        if (this instanceof xoy) {
            Spanned spannedFromHtml = Html.fromHtml(context.getString(((xoy) this).d()), zw8Var.c());
            spannedFromHtml.getClass();
            return new ek5(spannedFromHtml);
        }
        if (this instanceof voy) {
            voy voyVar = (voy) this;
            cpy[] cpyVarArrD3 = voyVar.d();
            ArrayList arrayList3 = new ArrayList(cpyVarArrD3.length);
            for (cpy cpyVar3 : cpyVarArrD3) {
                arrayList3.add(cpyVar3.a(context, new zw8()));
            }
            gk5[] gk5VarArr3 = (gk5[]) arrayList3.toArray(new gk5[0]);
            Spanned spannedFromHtml2 = Html.fromHtml(context.getString(voyVar.e(), Arrays.copyOf(gk5VarArr3, gk5VarArr3.length)), zw8Var.c());
            spannedFromHtml2.getClass();
            return new ek5(spannedFromHtml2);
        }
        if (!(this instanceof woy)) {
            if (this instanceof toy) {
                k530.l("This is only supported in Compose");
                return null;
            }
            k530.a();
            return null;
        }
        Spanned spannedFromHtml3 = Html.fromHtml(((woy) this).d(), zw8Var.c());
        if (zw8Var.f()) {
            CharSequence charSequenceSubSequence = spannedFromHtml3.subSequence(0, StringsKt.t0(spannedFromHtml3.toString()).toString().length());
            charSequenceSubSequence.getClass();
            spannedFromHtml3 = (Spanned) charSequenceSubSequence;
        } else {
            spannedFromHtml3.getClass();
        }
        return new ek5(spannedFromHtml3);
    }

    public final gk5 b(rk5 rk5Var) {
        if (this instanceof apy) {
            wce wceVar = (wce) rk5Var;
            wceVar.F0(3116950);
            wceVar.C();
            return new fk5(((apy) this).a.toString());
        }
        if (this instanceof bpy) {
            wce wceVar2 = (wce) rk5Var;
            wceVar2.F0(3118842);
            fk5 fk5Var = new fk5(uq50.d0(wceVar2, ((bpy) this).a));
            wceVar2.C();
            return fk5Var;
        }
        if (this instanceof uoy) {
            wce wceVar3 = (wce) rk5Var;
            wceVar3.F0(96751374);
            wceVar3.F0(3122098);
            uoy uoyVar = (uoy) this;
            cpy[] cpyVarArrD = uoyVar.d();
            ArrayList arrayList = new ArrayList(cpyVarArrD.length);
            for (cpy cpyVar : cpyVarArrD) {
                arrayList.add(cpyVar.b(wceVar3));
            }
            wceVar3.C();
            gk5[] gk5VarArr = (gk5[]) arrayList.toArray(new gk5[0]);
            fk5 fk5Var2 = new fk5(uq50.c0(uoyVar.e(), Arrays.copyOf(gk5VarArr, gk5VarArr.length), wceVar3));
            wceVar3.C();
            return fk5Var2;
        }
        if (this instanceof yoy) {
            wce wceVar4 = (wce) rk5Var;
            wceVar4.F0(3126791);
            yoy yoyVar = (yoy) this;
            fk5 fk5Var3 = new fk5(((Resources) wceVar4.n(AndroidCompositionLocals_androidKt.c)).getQuantityString(yoyVar.e(), yoyVar.d()));
            wceVar4.C();
            return fk5Var3;
        }
        if (this instanceof zoy) {
            wce wceVar5 = (wce) rk5Var;
            wceVar5.F0(97017633);
            wceVar5.F0(3130674);
            zoy zoyVar = (zoy) this;
            cpy[] cpyVarArrD2 = zoyVar.d();
            ArrayList arrayList2 = new ArrayList(cpyVarArrD2.length);
            for (cpy cpyVar2 : cpyVarArrD2) {
                arrayList2.add(cpyVar2.b(wceVar5));
            }
            wceVar5.C();
            gk5[] gk5VarArr2 = (gk5[]) arrayList2.toArray(new gk5[0]);
            fk5 fk5Var4 = new fk5(uq50.V(zoyVar.f(), zoyVar.e(), Arrays.copyOf(gk5VarArr2, gk5VarArr2.length), wceVar5));
            wceVar5.C();
            return fk5Var4;
        }
        if (this instanceof xoy) {
            wce wceVar6 = (wce) rk5Var;
            wceVar6.F0(3135988);
            Spanned spannedFromHtml = Html.fromHtml(uq50.d0(wceVar6, ((xoy) this).d()), 63);
            spannedFromHtml.getClass();
            dk5 dk5Var = new dk5(dpy.j(spannedFromHtml, wceVar6));
            wceVar6.C();
            return dk5Var;
        }
        if (this instanceof voy) {
            wce wceVar7 = (wce) rk5Var;
            wceVar7.F0(3139003);
            voy voyVar = (voy) this;
            int iE = voyVar.e();
            cpy[] cpyVarArrD3 = voyVar.d();
            cpy[] cpyVarArr = (cpy[]) Arrays.copyOf(cpyVarArrD3, cpyVarArrD3.length);
            wceVar7.F0(127039334);
            ArrayList arrayList3 = new ArrayList(cpyVarArr.length);
            for (cpy cpyVar3 : cpyVarArr) {
                arrayList3.add(cpyVar3.b(wceVar7));
            }
            wceVar7.C();
            gk5[] gk5VarArr3 = (gk5[]) arrayList3.toArray(new gk5[0]);
            Spanned spannedFromHtml2 = Html.fromHtml(uq50.c0(iE, Arrays.copyOf(gk5VarArr3, gk5VarArr3.length), wceVar7), 63);
            spannedFromHtml2.getClass();
            dk5 dk5Var2 = new dk5(dpy.j(spannedFromHtml2, wceVar7));
            wceVar7.C();
            return dk5Var2;
        }
        if (!(this instanceof woy)) {
            if (this instanceof toy) {
                wce wceVar8 = (wce) rk5Var;
                wceVar8.F0(3159199);
                wceVar8.C();
                return new dk5(((toy) this).d());
            }
            wce wceVar9 = (wce) rk5Var;
            wceVar9.F0(3117357);
            wceVar9.C();
            k530.a();
            return null;
        }
        wce wceVar10 = (wce) rk5Var;
        wceVar10.F0(97416944);
        zw8 zw8Var = (zw8) wceVar10.n(b39.d);
        Spanned spannedFromHtml3 = Html.fromHtml(((woy) this).d(), zw8Var.c());
        if (zw8Var.f()) {
            CharSequence charSequenceSubSequence = spannedFromHtml3.subSequence(0, StringsKt.t0(spannedFromHtml3.toString()).toString().length());
            charSequenceSubSequence.getClass();
            spannedFromHtml3 = (Spanned) charSequenceSubSequence;
        } else {
            spannedFromHtml3.getClass();
        }
        dk5 dk5Var3 = new dk5(dpy.j(spannedFromHtml3, wceVar10));
        wceVar10.C();
        return dk5Var3;
    }

    public final String c(rk5 rk5Var, int i) {
        return b(rk5Var).toString();
    }
}
