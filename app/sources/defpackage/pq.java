package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pq implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gh5 c;

    public /* synthetic */ pq(gh5 gh5Var, byte b) {
        this.b = b;
        this.c = gh5Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b = this.b;
        gh5 gh5Var = this.c;
        switch (b) {
            case 0:
                bs bsVar = (bs) obj;
                rk5 rk5Var = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                bsVar.getClass();
                obj2.getClass();
                if ((iIntValue & 6) == 0) {
                    i = iIntValue | ((iIntValue & 8) == 0 ? ((wce) rk5Var).h(bsVar) : ((wce) rk5Var).j(bsVar) ? 4 : 2);
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= (iIntValue & 64) == 0 ? ((wce) rk5Var).h(obj2) : ((wce) rk5Var).j(obj2) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(i & 1, (i & 147) != 146)) {
                    bsVar.c(null, null, null, null, d0f.d, wceVar, 100663296 | ((i << 27) & 1879048192));
                    gh5Var.invoke(bsVar, obj2, wceVar, Integer.valueOf(i & 126));
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                Object obj5 = (iwh) obj;
                ((Integer) obj2).getClass();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(obj5) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 131) != 130)) {
                    gh5Var.invoke(obj5, wceVar2, Integer.valueOf(iIntValue2 & 14));
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                rk5 rk5Var3 = (rk5) obj3;
                int iD = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iD & 1, (iD & 129) != 128)) {
                    gh5Var.invoke(wceVar3, 6);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                Object obj6 = (ek3) obj;
                Integer num = (Integer) obj2;
                int iIntValue3 = num.intValue();
                rk5 rk5Var4 = (rk5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                obj6.getClass();
                if ((iIntValue4 & 6) == 0) {
                    i2 = (((wce) rk5Var4).h(obj6) ? 4 : 2) | iIntValue4;
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((wce) rk5Var4).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(i2 & 1, (i2 & 147) != 146)) {
                    gh5Var.invoke(obj6, num, wceVar4, Integer.valueOf((i2 & 14) | 384 | (i2 & SyslogConstants.LOG_ALERT)));
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }
}
