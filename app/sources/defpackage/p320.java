package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.invalid.localmunity.service.privacy.a;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p320 implements o220 {
    public static final long l;
    public final jpi a;
    public final o120 b;
    public final io6 c;
    public final py10 d;
    public final IAllTrailsService e;
    public final o0j f;
    public final oqh g;
    public final ofy h;
    public final s9 i;
    public final k8r j;
    public final pyx k;

    static {
        vu9 vu9Var = wu9.c;
        l = bb20.G0(30, cv9.SECONDS);
    }

    public p320(jpi jpiVar, o120 o120Var, io6 io6Var, py10 py10Var, IAllTrailsService iAllTrailsService, o0j o0jVar, oqh oqhVar, ofy ofyVar, s9 s9Var, k8r k8rVar, pyx pyxVar) {
        this.a = jpiVar;
        this.b = o120Var;
        this.c = io6Var;
        this.d = py10Var;
        this.e = iAllTrailsService;
        this.f = o0jVar;
        this.g = oqhVar;
        this.h = ofyVar;
        this.i = s9Var;
        this.j = k8rVar;
        this.k = pyxVar;
    }

    public static i020 q(fy10 fy10Var, ArrayList arrayList) {
        long remoteId = fy10Var.getRemoteId();
        long localId = fy10Var.getLocalId();
        long userId = fy10Var.getUserId();
        String name = fy10Var.getName();
        String description = fy10Var.getDescription();
        if (description == null) {
            description = "";
        }
        fy10.b type = fy10Var.getType();
        if (type == null) {
            type = fy10.b.USER_CUSTOM;
        }
        s320 s320VarA = l020.a(type);
        Integer order = fy10Var.getOrder();
        int iIntValue = order != null ? order.intValue() : 0;
        a privacyLevel = fy10Var.getPrivacyLevel();
        if (privacyLevel == null) {
            k530.f("expected privacy preference level!");
            return null;
        }
        boolean isCollaborative = fy10Var.getIsCollaborative();
        String updatedAt = null;
        long ownerId = fy10Var.getOwnerId();
        i2l metadata = fy10Var.getMetadata();
        if (metadata != null) {
            updatedAt = metadata.getUpdatedAt();
        }
        return new i020(remoteId, localId, userId, name, description, s320VarA, iIntValue, privacyLevel, isCollaborative, ownerId, arrayList, uhj.z(updatedAt));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object a(long j, long j2, long j3, yk6 yk6Var, x120 x120Var) {
        p220 p220Var;
        if (yk6Var instanceof p220) {
            p220Var = (p220) yk6Var;
            int i = p220Var.j;
            if ((i & Level.ALL_INT) != 0) {
                p220Var.j = i - Level.ALL_INT;
            } else {
                p220Var = new p220(this, yk6Var);
            }
        } else {
            p220Var = new p220(this, yk6Var);
        }
        p220 p220Var2 = p220Var;
        Object objK0 = p220Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = p220Var2.j;
        if (i2 == 0) {
            hzg.W(objK0);
            q220 q220Var = new q220(this, j, x120Var, j2, j3, null);
            p220Var2.j = 1;
            objK0 = ln1.K0(this.c, q220Var, p220Var2);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, String str2, yk6 yk6Var) {
        r220 r220Var;
        if (yk6Var instanceof r220) {
            r220Var = (r220) yk6Var;
            int i = r220Var.j;
            if ((i & Level.ALL_INT) != 0) {
                r220Var.j = i - Level.ALL_INT;
            } else {
                r220Var = new r220(this, yk6Var);
            }
        } else {
            r220Var = new r220(this, yk6Var);
        }
        Object objK0 = r220Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = r220Var.j;
        if (i2 == 0) {
            hzg.W(objK0);
            s220 s220Var = new s220(this, str, str2, null);
            r220Var.j = 1;
            objK0 = ln1.K0(this.c, s220Var, r220Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, yk6 yk6Var) {
        t220 t220Var;
        if (yk6Var instanceof t220) {
            t220Var = (t220) yk6Var;
            int i = t220Var.j;
            if ((i & Level.ALL_INT) != 0) {
                t220Var.j = i - Level.ALL_INT;
            } else {
                t220Var = new t220(this, yk6Var);
            }
        } else {
            t220Var = new t220(this, yk6Var);
        }
        Object objK0 = t220Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t220Var.j;
        if (i2 == 0) {
            hzg.W(objK0);
            u220 u220Var = new u220(this, j, null, (byte) 0);
            t220Var.j = 1;
            objK0 = ln1.K0(this.c, u220Var, t220Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    public final x220 d(long j) {
        o120 o120Var = this.b;
        a120 a120Var = (a120) o120Var.a;
        return new x220(p45.G(new xdd(new vpn(new dbe(mwr.F(a120Var.a, true, new String[]{r020.TABLE_NAME, "userlists"}, new bz0(j, (Object) a120Var, (byte) 21)), (byte) 7), (byte) 23), new aw10(), (byte) 1), o120Var.c), this, (byte) 0);
    }

    public final xdd e(long j) {
        py10 py10Var = this.d;
        return new xdd(new x220(p45.G(mwr.F(py10Var.a, false, new String[]{"userlists"}, new ny10(j, py10Var, (byte) 4)), this.c), this, (byte) 1), new mkq(), (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object f(long j, long j2, yk6 yk6Var) {
        a320 a320Var;
        if (yk6Var instanceof a320) {
            a320Var = (a320) yk6Var;
            int i = a320Var.j;
            if ((i & Level.ALL_INT) != 0) {
                a320Var.j = i - Level.ALL_INT;
            } else {
                a320Var = new a320(this, yk6Var);
            }
        } else {
            a320Var = new a320(this, yk6Var);
        }
        a320 a320Var2 = a320Var;
        Object objK0 = a320Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a320Var2.j;
        if (i2 == 0) {
            hzg.W(objK0);
            b320 b320Var = new b320(this, j, j2, null);
            a320Var2.j = 1;
            objK0 = ln1.K0(this.c, b320Var, a320Var2);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object g(long j, long j2, yk6 yk6Var) {
        c320 c320Var;
        if (yk6Var instanceof c320) {
            c320Var = (c320) yk6Var;
            int i = c320Var.j;
            if ((i & Level.ALL_INT) != 0) {
                c320Var.j = i - Level.ALL_INT;
            } else {
                c320Var = new c320(this, yk6Var);
            }
        } else {
            c320Var = new c320(this, yk6Var);
        }
        c320 c320Var2 = c320Var;
        Object objK0 = c320Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c320Var2.j;
        if (i2 == 0) {
            hzg.W(objK0);
            d320 d320Var = new d320(this, j2, j, null, (byte) 0);
            c320Var2.j = 1;
            objK0 = ln1.K0(this.c, d320Var, c320Var2);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(long j, yk6 yk6Var) {
        e320 e320Var;
        if (yk6Var instanceof e320) {
            e320Var = (e320) yk6Var;
            int i = e320Var.j;
            if ((i & Level.ALL_INT) != 0) {
                e320Var.j = i - Level.ALL_INT;
            } else {
                e320Var = new e320(this, yk6Var);
            }
        } else {
            e320Var = new e320(this, yk6Var);
        }
        Object objK0 = e320Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = e320Var.j;
        if (i2 == 0) {
            hzg.W(objK0);
            u220 u220Var = new u220(this, j, null, (byte) 1);
            e320Var.j = 1;
            objK0 = ln1.K0(this.c, u220Var, e320Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object i(long j, long j2, yk6 yk6Var) {
        h320 h320Var;
        if (yk6Var instanceof h320) {
            h320Var = (h320) yk6Var;
            int i = h320Var.j;
            if ((i & Level.ALL_INT) != 0) {
                h320Var.j = i - Level.ALL_INT;
            } else {
                h320Var = new h320(this, yk6Var);
            }
        } else {
            h320Var = new h320(this, yk6Var);
        }
        h320 h320Var2 = h320Var;
        Object objK0 = h320Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = h320Var2.j;
        if (i2 == 0) {
            hzg.W(objK0);
            d320 d320Var = new d320(this, j, j2, null, (byte) 1);
            h320Var2.j = 1;
            objK0 = ln1.K0(this.c, d320Var, h320Var2);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object j(long j, long j2, yk6 yk6Var) {
        i320 i320Var;
        if (yk6Var instanceof i320) {
            i320Var = (i320) yk6Var;
            int i = i320Var.j;
            if ((i & Level.ALL_INT) != 0) {
                i320Var.j = i - Level.ALL_INT;
            } else {
                i320Var = new i320(this, yk6Var);
            }
        } else {
            i320Var = new i320(this, yk6Var);
        }
        i320 i320Var2 = i320Var;
        Object objK0 = i320Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i320Var2.j;
        if (i2 == 0) {
            hzg.W(objK0);
            d320 d320Var = new d320(this, j2, j, null, (byte) 2);
            i320Var2.j = 1;
            objK0 = ln1.K0(this.c, d320Var, i320Var2);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object k(long j, long j2, yk6 yk6Var) {
        j320 j320Var;
        if (yk6Var instanceof j320) {
            j320Var = (j320) yk6Var;
            int i = j320Var.j;
            if ((i & Level.ALL_INT) != 0) {
                j320Var.j = i - Level.ALL_INT;
            } else {
                j320Var = new j320(this, yk6Var);
            }
        } else {
            j320Var = new j320(this, yk6Var);
        }
        j320 j320Var2 = j320Var;
        Object objK0 = j320Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = j320Var2.j;
        if (i2 == 0) {
            hzg.W(objK0);
            c4t c4tVar = new c4t(this, j, j2, null);
            j320Var2.j = 1;
            objK0 = ln1.K0(this.c, c4tVar, j320Var2);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(long j, yk6 yk6Var) {
        k320 k320Var;
        if (yk6Var instanceof k320) {
            k320Var = (k320) yk6Var;
            int i = k320Var.j;
            if ((i & Level.ALL_INT) != 0) {
                k320Var.j = i - Level.ALL_INT;
            } else {
                k320Var = new k320(this, yk6Var);
            }
        } else {
            k320Var = new k320(this, yk6Var);
        }
        Object objK0 = k320Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k320Var.j;
        if (i2 == 0) {
            hzg.W(objK0);
            b85 b85Var = new b85((Object) this, j, (Continuation) null, (byte) 9);
            k320Var.j = 1;
            objK0 = ln1.K0(this.c, b85Var, k320Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object m(long j, long j2, yk6 yk6Var) {
        l320 l320Var;
        Object objB;
        if (yk6Var instanceof l320) {
            l320Var = (l320) yk6Var;
            int i = l320Var.j;
            if ((i & Level.ALL_INT) != 0) {
                l320Var.j = i - Level.ALL_INT;
            } else {
                l320Var = new l320(this, yk6Var);
            }
        } else {
            l320Var = new l320(this, yk6Var);
        }
        l320 l320Var2 = l320Var;
        Object obj = l320Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = l320Var2.j;
        if (i2 == 0) {
            hzg.W(obj);
            l320Var2.j = 1;
            objB = this.f.b(j, j2, l320Var2);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (objB instanceof fct) {
            return objB;
        }
        try {
            h220 h220Var = (h220) objB;
            fy10 fy10Var = h220Var.a;
            List list = h220Var.b;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((r020) it.next()).toDomainDefault());
            }
            return q(fy10Var, arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(long j, yk6 yk6Var) {
        m320 m320Var;
        if (yk6Var instanceof m320) {
            m320Var = (m320) yk6Var;
            int i = m320Var.j;
            if ((i & Level.ALL_INT) != 0) {
                m320Var.j = i - Level.ALL_INT;
            } else {
                m320Var = new m320(this, yk6Var);
            }
        } else {
            m320Var = new m320(this, yk6Var);
        }
        Object objK0 = m320Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = m320Var.j;
        if (i2 == 0) {
            hzg.W(objK0);
            b22 b22Var = new b22(this, j, null, HttpConstants.CR);
            m320Var.j = 1;
            objK0 = ln1.K0(this.c, b22Var, m320Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object o(long j, long j2, yk6 yk6Var) {
        n320 n320Var;
        if (yk6Var instanceof n320) {
            n320Var = (n320) yk6Var;
            int i = n320Var.j;
            if ((i & Level.ALL_INT) != 0) {
                n320Var.j = i - Level.ALL_INT;
            } else {
                n320Var = new n320(this, yk6Var);
            }
        } else {
            n320Var = new n320(this, yk6Var);
        }
        n320 n320Var2 = n320Var;
        Object objK0 = n320Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = n320Var2.j;
        if (i2 == 0) {
            hzg.W(objK0);
            vl4 vl4Var = new vl4(this, j2, j, (Continuation) null);
            n320Var2.j = 1;
            objK0 = ln1.K0(this.c, vl4Var, n320Var2);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(long j, yk6 yk6Var) {
        o320 o320Var;
        if (yk6Var instanceof o320) {
            o320Var = (o320) yk6Var;
            int i = o320Var.j;
            if ((i & Level.ALL_INT) != 0) {
                o320Var.j = i - Level.ALL_INT;
            } else {
                o320Var = new o320(this, yk6Var);
            }
        } else {
            o320Var = new o320(this, yk6Var);
        }
        Object objK0 = o320Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = o320Var.j;
        if (i2 == 0) {
            hzg.W(objK0);
            u220 u220Var = new u220(this, j, null, (byte) 3);
            o320Var.j = 1;
            objK0 = ln1.K0(this.c, u220Var, o320Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }
}
