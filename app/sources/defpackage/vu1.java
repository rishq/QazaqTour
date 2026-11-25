package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vu1 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;

    public /* synthetic */ vu1(int i, byte b) {
        this.b = b;
        this.c = i;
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
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        int i = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    o7l o7lVarI = hzg.i(phw.n(l7lVar, 40.0f), pwt.a);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarN = yg8.n(o7lVarI, my8.d.d(wceVar), bb20.k);
                    mok mokVarC = rj3.c(jy9.g, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarN);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    vlf.u.I(dpy.e(R.string.poi_multiple_nearby_overflow_count, dpy.f(String.valueOf(i))), null, null, m29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                ookVar.getClass();
                znkVar.getClass();
                jdq jdqVarS = znkVar.S(((b96) obj3).a);
                return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new ir(jdqVarS, i, (byte) 1));
            case 2:
                ook ookVar2 = (ook) obj;
                znk znkVar2 = (znk) obj2;
                ookVar2.getClass();
                znkVar2.getClass();
                int i2 = i * 2;
                jdq jdqVarS2 = znkVar2.S(e96.i(i2, i2, ((b96) obj3).a));
                int i3 = jdqVarS2.b - i2;
                if (i3 < 0) {
                    i3 = 0;
                }
                int i4 = jdqVarS2.c - i2;
                return ook.w0(ookVar2, i3, i4 >= 0 ? i4 : 0, new ir(jdqVarS2, i, (byte) 2));
            case 3:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    vlf vlfVar = vlf.u;
                    bpy bpyVar = new bpy(i);
                    viy viyVar = viy.Size200;
                    zfx.b.getClass();
                    vlfVar.J(bpyVar, ut3.J0(l7l.b, 0.0f, y29.E, 0.0f, y29.C, 5), null, null, viyVar, 0, 0, null, null, null, wceVar2, 24576, 1004);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 4:
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    vlf.u.y(new bpy(i), ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7), new uhy(3), null, riy.Size500, null, null, 0, 0, null, wceVar3, 24624, 0, 1000);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    vlf.u.I(new bpy(i), null, null, null, null, 0, 0, null, null, null, wceVar4, 0, 0, 1022);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
        }
    }
}
