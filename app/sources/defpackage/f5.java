package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f5 implements egh {
    public egh a(zk5 zk5Var, String str) {
        xzo xzoVarC = zk5Var.c();
        ceh cehVarC = c();
        xzoVarC.getClass();
        cehVarC.getClass();
        Map map = (Map) ((Map) xzoVarC.e).get(cehVarC);
        egh eghVar = map != null ? (egh) map.get(str) : null;
        if (!(eghVar instanceof egh)) {
            eghVar = null;
        }
        if (eghVar != null) {
            return eghVar;
        }
        Object obj = ((Map) xzoVarC.f).get(cehVarC);
        Function1 function1 = p310.f(1, obj) ? (Function1) obj : null;
        if (function1 != null) {
            return (egh) function1.invoke(str);
        }
        return null;
    }

    public egh b(taa taaVar, Object obj) {
        obj.getClass();
        return taaVar.c().e(obj, c());
    }

    public abstract ceh c();

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Object objA;
        emv descriptor = getDescriptor();
        zk5 zk5VarB = xh8Var.b(descriptor);
        els elsVar = new els();
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            objA = ut3Var.A(getDescriptor(), 1, f9j.q(this, zk5VarB, ut3Var.j(getDescriptor(), 0)), null);
        } else {
            Object objA2 = null;
            while (true) {
                int iY = zk5VarB.y(getDescriptor());
                if (iY == -1) {
                    if (objA2 != null) {
                        objA = objA2;
                        break;
                    }
                    bwm.s((String) elsVar.b, "Polymorphic value has not been read for class ");
                    return null;
                }
                if (iY != 0) {
                    Object obj = elsVar.b;
                    if (iY != 1) {
                        StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                        String str = (String) obj;
                        if (str == null) {
                            str = "unknown class";
                        }
                        sb.append(str);
                        sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                        sb.append(iY);
                        throw new SerializationException(sb.toString());
                    }
                    if (obj == null) {
                        k530.l("Cannot read polymorphic value before its type token");
                        return null;
                    }
                    elsVar.b = obj;
                    objA2 = zk5VarB.A(getDescriptor(), iY, f9j.q(this, zk5VarB, (String) obj), null);
                } else {
                    elsVar.b = zk5VarB.j(getDescriptor(), iY);
                }
            }
        }
        zk5VarB.a(descriptor);
        return objA;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        obj.getClass();
        egh eghVarR = f9j.r(this, taaVar, obj);
        emv descriptor = getDescriptor();
        bl5 bl5VarB = taaVar.b(descriptor);
        bl5VarB.p(getDescriptor(), 0, eghVarR.getDescriptor().i());
        bl5VarB.k(getDescriptor(), 1, eghVarR, obj);
        bl5VarB.a(descriptor);
    }
}
