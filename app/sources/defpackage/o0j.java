package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o0j implements jni {
    public final IAllTrailsService a;
    public final ti00 b;
    public final ofy c;
    public final io6 d;

    public o0j(IAllTrailsService iAllTrailsService, ti00 ti00Var, ofy ofyVar, io6 io6Var) {
        iAllTrailsService.getClass();
        ti00Var.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.a = iAllTrailsService;
        this.b = ti00Var;
        this.c = ofyVar;
        this.d = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, yk6 yk6Var) {
        d0j d0jVar;
        Object objC;
        if (yk6Var instanceof d0j) {
            d0jVar = (d0j) yk6Var;
            int i = d0jVar.j;
            if ((i & Level.ALL_INT) != 0) {
                d0jVar.j = i - Level.ALL_INT;
            } else {
                d0jVar = new d0j(this, yk6Var);
            }
        } else {
            d0jVar = new d0j(this, yk6Var);
        }
        Object obj = d0jVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = d0jVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            d0jVar.j = 1;
            objC = c(str, d0jVar);
            if (objC == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objC = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (!(objC instanceof fct)) {
            objC = i220.c(((h220) objC).a);
        }
        if (objC instanceof fct) {
            return null;
        }
        return objC;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(long j, long j2, yk6 yk6Var) {
        e0j e0jVar;
        if (yk6Var instanceof e0j) {
            e0jVar = (e0j) yk6Var;
            int i = e0jVar.j;
            if ((i & Level.ALL_INT) != 0) {
                e0jVar.j = i - Level.ALL_INT;
            } else {
                e0jVar = new e0j(this, yk6Var);
            }
        } else {
            e0jVar = new e0j(this, yk6Var);
        }
        e0j e0jVar2 = e0jVar;
        Object objK0 = e0jVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = e0jVar2.j;
        if (i2 == 0) {
            hzg.W(objK0);
            f0j f0jVar = new f0j(j, j2, this, null);
            e0jVar2.j = 1;
            objK0 = ln1.K0(this.d, f0jVar, e0jVar2);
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
    public final Object c(String str, yk6 yk6Var) {
        g0j g0jVar;
        if (yk6Var instanceof g0j) {
            g0jVar = (g0j) yk6Var;
            int i = g0jVar.j;
            if ((i & Level.ALL_INT) != 0) {
                g0jVar.j = i - Level.ALL_INT;
            } else {
                g0jVar = new g0j(this, yk6Var);
            }
        } else {
            g0jVar = new g0j(this, yk6Var);
        }
        Object objK0 = g0jVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g0jVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            z1c z1cVar = new z1c(this, str, continuation, (byte) 29);
            g0jVar.j = 1;
            objK0 = ln1.K0(this.d, z1cVar, g0jVar);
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

    /* JADX WARN: Code duplicated, block: B:32:0x00c0 A[PHI: r0 r1 r2 r4 r12
  0x00c0: PHI (r0v5 fy10) = (r0v2 fy10), (r0v9 fy10) binds: [B:30:0x00bc, B:19:0x005b] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r1v7 java.lang.Object) = (r1v5 java.lang.Object), (r1v1 java.lang.Object) binds: [B:30:0x00bc, B:19:0x005b] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r2v8 long) = (r2v6 long), (r2v16 long) binds: [B:30:0x00bc, B:19:0x005b] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r4v2 o0j) = (r4v1 o0j), (r4v6 o0j) binds: [B:30:0x00bc, B:19:0x005b] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r12v6 long) = (r12v4 long), (r12v14 long) binds: [B:30:0x00bc, B:19:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:44:0x0108  */
    /* JADX WARN: Code duplicated, block: B:45:0x0112  */
    /* JADX WARN: Code duplicated, block: B:50:0x0129  */
    /* JADX WARN: Code duplicated, block: B:51:0x012c  */
    /* JADX WARN: Code duplicated, block: B:54:0x013d  */
    /* JADX WARN: Code duplicated, block: B:58:0x015e  */
    /* JADX WARN: Code duplicated, block: B:60:0x016d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0188  */
    /* JADX WARN: Code duplicated, block: B:80:0x0175 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01a9, code lost:
    
        if (r1 == r6) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(long r20, long r22, com.alltrails.model.rpc.response.UserListCollectionResponse.NetworkUserList r24, defpackage.yk6 r25) {
        /*
            Method dump skipped, instruction units count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o0j.d(long, long, com.alltrails.model.rpc.response.UserListCollectionResponse$NetworkUserList, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object e(long j, long j2, yk6 yk6Var) {
        i0j i0jVar;
        if (yk6Var instanceof i0j) {
            i0jVar = (i0j) yk6Var;
            int i = i0jVar.j;
            if ((i & Level.ALL_INT) != 0) {
                i0jVar.j = i - Level.ALL_INT;
            } else {
                i0jVar = new i0j(this, yk6Var);
            }
        } else {
            i0jVar = new i0j(this, yk6Var);
        }
        i0j i0jVar2 = i0jVar;
        Object objS = i0jVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i0jVar2.j;
        if (i2 == 0) {
            hzg.W(objS);
            ili iliVar = ili.List;
            j0j j0jVar = new j0j(j, j2, this, null);
            i0jVar2.j = 1;
            objS = u2j.S(this.c, iliVar, j0jVar, i0jVar2);
            if (objS == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objS);
        }
        objS.getClass();
        return objS;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(ArrayList arrayList, yk6 yk6Var) {
        l0j l0jVar;
        if (yk6Var instanceof l0j) {
            l0jVar = (l0j) yk6Var;
            int i = l0jVar.j;
            if ((i & Level.ALL_INT) != 0) {
                l0jVar.j = i - Level.ALL_INT;
            } else {
                l0jVar = new l0j(this, yk6Var);
            }
        } else {
            l0jVar = new l0j(this, yk6Var);
        }
        Object objS = l0jVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = l0jVar.j;
        if (i2 == 0) {
            hzg.W(objS);
            if (arrayList.isEmpty()) {
                return y9a.b;
            }
            ili iliVar = ili.Maps;
            m0j m0jVar = new m0j(arrayList, this, null);
            l0jVar.j = 1;
            objS = u2j.S(this.c, iliVar, m0jVar, l0jVar);
            if (objS == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objS);
        }
        objS.getClass();
        return objS;
    }
}
