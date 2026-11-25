package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.invalid.localponent.RatingView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pf9 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;

    public /* synthetic */ pf9(float f, byte b) {
        this.b = b;
        this.c = f;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        float f = this.c;
        byte b2 = 2;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hj30.h(f, (rk5) obj, p45.i0(1));
                break;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = RatingView.k;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-925250483, wceVar, new pf9(f, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            case 2:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = RatingView.k;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    a0t.o.L(this.c, null, wceVar2, 0, 6);
                } else {
                    wceVar2.w0();
                }
                break;
            case 3:
                a0t a0tVar = a0t.o;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    a0tVar.B(this.c, null, null, wceVar3, 0, 6);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                c8j.u(f, (rk5) obj, p45.i0(7));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ pf9(float f, int i, byte b) {
        this.b = b;
        this.c = f;
    }
}
