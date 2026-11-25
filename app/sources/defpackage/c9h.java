package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.http.LinkHeader;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c9h implements egh {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;

    public c9h(ceh cehVar) {
        cehVar.getClass();
        this.b = cehVar;
        this.c = ut3.W("JsonContentPolymorphicSerializer<" + cehVar.A() + '>', vuq.u, new emv[0]);
    }

    public abstract Object a(Object obj);

    public abstract Object b(Object obj);

    public egh c(k9h k9hVar) {
        k9hVar.getClass();
        k9h k9hVar2 = (k9h) l9h.g(k9hVar).get(LinkHeader.Parameters.Type);
        String strK = k9hVar2 != null ? l9h.h(k9hVar2).k() : null;
        if (Intrinsics.f(strK, "explore_collection")) {
            return qxb.Companion.serializer();
        }
        return Intrinsics.f(strK, "sponsored_list") ? fyb.Companion.serializer() : nyb.INSTANCE.serializer();
    }

    public abstract Object d(Object obj, Object obj2);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Object objD;
        switch (this.a) {
            case 0:
                h9h h9hVarP = oo3.p(xh8Var);
                k9h k9hVarH = h9hVarP.h();
                egh eghVarC = c(k9hVarH);
                eghVarC.getClass();
                u8h u8hVarD = h9hVarP.d();
                u8hVarD.getClass();
                return ga20.j(u8hVarD, k9hVarH, eghVarC, null);
            default:
                Object obj = cvt.g;
                egh eghVar = (egh) this.c;
                egh eghVar2 = (egh) this.b;
                emv descriptor = getDescriptor();
                zk5 zk5VarB = xh8Var.b(descriptor);
                if (zk5VarB instanceof q78) {
                    ut3 ut3Var = (ut3) zk5VarB;
                    objD = d(ut3Var.A(getDescriptor(), 0, eghVar2, null), ut3Var.A(getDescriptor(), 1, eghVar, null));
                } else {
                    Object objA = obj;
                    Object objA2 = objA;
                    while (true) {
                        int iY = zk5VarB.y(getDescriptor());
                        if (iY != -1) {
                            if (iY == 0) {
                                objA = zk5VarB.A(getDescriptor(), 0, eghVar2, null);
                            } else {
                                if (iY != 1) {
                                    throw new SerializationException(fbu.f(iY, "Invalid index: "));
                                }
                                objA2 = zk5VarB.A(getDescriptor(), 1, eghVar, null);
                            }
                        } else {
                            if (objA == obj) {
                                throw new SerializationException("Element 'key' is missing");
                            }
                            if (objA2 == obj) {
                                throw new SerializationException("Element 'value' is missing");
                            }
                            objD = d(objA, objA2);
                        }
                    }
                }
                zk5VarB.a(descriptor);
                return objD;
        }
    }

    @Override // defpackage.egh
    public emv getDescriptor() {
        return (gmv) this.c;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) throws IllegalAccessException, InvocationTargetException {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                obj.getClass();
                ceh cehVar = (ceh) obj2;
                egh eghVarE = taaVar.c().e(obj, cehVar);
                if (eghVarE == null) {
                    Class<?> cls = obj.getClass();
                    uos uosVar = tos.a;
                    egh eghVarK0 = jq6.k0(uosVar.b(cls));
                    if (eghVarK0 == null) {
                        ceh cehVarB = uosVar.b(obj.getClass());
                        String strA = cehVarB.A();
                        if (strA == null) {
                            strA = String.valueOf(cehVarB);
                        }
                        throw new SerializationException(u.k("Class '", strA, "' is not registered for polymorphic serialization ", "in the scope of '" + cehVar.A() + CoreConstants.SINGLE_QUOTE_CHAR, ".\nMark the base class as 'sealed' or register the serializer explicitly."));
                    }
                    eghVarE = eghVarK0;
                }
                eghVarE.serialize(taaVar, obj);
                return;
            default:
                bl5 bl5VarB = taaVar.b(getDescriptor());
                bl5VarB.k(getDescriptor(), 0, (egh) obj2, a(obj));
                bl5VarB.k(getDescriptor(), 1, (egh) this.c, b(obj));
                bl5VarB.a(getDescriptor());
                return;
        }
    }

    public c9h(egh eghVar, egh eghVar2) {
        this.b = eghVar;
        this.c = eghVar2;
    }
}
