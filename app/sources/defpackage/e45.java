package defpackage;

import ch.qos.logback.classic.Level;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e45 extends w1p {
    public final w25 b;
    public final e35 c;
    public final sb60 d;

    public e45(w25 w25Var, e35 e35Var, sb60 sb60Var) {
        this.b = w25Var;
        this.c = e35Var;
        this.d = sb60Var;
    }

    public static v1p e(l25 l25Var) {
        l25.a previousPageLink = l25Var.getPreviousPageLink();
        String strM564getUrlSuffixtX02TgY = previousPageLink != null ? previousPageLink.m564getUrlSuffixtX02TgY() : null;
        x35 x35Var = strM564getUrlSuffixtX02TgY != null ? new x35(strM564getUrlSuffixtX02TgY) : null;
        l25.a nextPageLink = l25Var.getNextPageLink();
        String strM564getUrlSuffixtX02TgY2 = nextPageLink != null ? nextPageLink.m564getUrlSuffixtX02TgY() : null;
        w35 w35Var = strM564getUrlSuffixtX02TgY2 != null ? new w35(strM564getUrlSuffixtX02TgY2) : null;
        return (l25Var.getComments().isEmpty() && x35Var == null && w35Var == null) ? new s1p(p35.b) : new u1p(x35Var, w35Var, l25Var.getComments());
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x0099  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w1p
    public final Object c(r1p r1pVar, yk6 yk6Var) throws Throwable {
        z35 z35Var;
        e45 e45Var;
        Object objF;
        Object obj;
        Object s1pVar;
        e35 e35Var;
        v1p s1pVar2;
        e45 e45Var2;
        l25 page;
        v1p v1pVar;
        boolean z;
        if (yk6Var instanceof z35) {
            z35Var = (z35) yk6Var;
            int i = z35Var.l;
            if ((i & Level.ALL_INT) != 0) {
                z35Var.l = i - Level.ALL_INT;
            } else {
                z35Var = new z35(this, yk6Var);
            }
        } else {
            z35Var = new z35(this, yk6Var);
        }
        Object obj2 = z35Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = z35Var.l;
        if (i2 != 0) {
            if (i2 == 1) {
                e45 e45Var3 = z35Var.i;
                r1p r1pVar2 = z35Var.h;
                hzg.W(obj2);
                e45Var = e45Var3;
                r1pVar = r1pVar2;
                obj = obj2;
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e45Var2 = z35Var.i;
                hzg.W(obj2);
            }
            v1pVar = (v1p) obj2;
            if (v1pVar instanceof s1p) {
                e45Var2.getClass();
                z = Intrinsics.f(((s1p) v1pVar).b, p35.b);
            }
            ((m4w) e45Var2.d.f).a(Boolean.valueOf(z));
            return obj2;
        }
        hzg.W(obj2);
        y35 y35Var = (y35) r1pVar.a();
        if (y35Var == null) {
            e45Var = this;
            if (r1pVar instanceof q1p) {
                z35Var.h = null;
                z35Var.i = e45Var;
                z35Var.l = 2;
                e35Var = this.c;
                if (e35Var != null || (page = e35Var.getPage()) == null) {
                    s1pVar2 = new s1p(s35.b);
                } else {
                    s1pVar2 = e(page);
                }
                j(s1pVar2);
                if (s1pVar2 != vo6Var) {
                    e45Var2 = e45Var;
                    obj2 = s1pVar2;
                }
            } else {
                s1pVar = new s1p(p35.b);
                e45Var2 = e45Var;
                obj2 = s1pVar;
            }
            v1pVar = (v1p) obj2;
            if (v1pVar instanceof s1p) {
                e45Var2.getClass();
                if (Intrinsics.f(((s1p) v1pVar).b, p35.b)) {
                }
            }
            ((m4w) e45Var2.d.f).a(Boolean.valueOf(z));
            return obj2;
        }
        z35Var.h = r1pVar;
        z35Var.i = this;
        z35Var.l = 1;
        if (y35Var instanceof v35) {
            objF = h(z35Var);
        } else if (y35Var instanceof x35) {
            objF = i((x35) y35Var, z35Var);
        } else {
            if (!(y35Var instanceof w35)) {
                k530.a();
                return null;
            }
            objF = f(((w35) y35Var).a, z35Var);
        }
        if (objF != vo6Var) {
            obj = objF;
            e45Var = this;
        }
        return vo6Var;
        s1pVar = (v1p) obj;
        if (s1pVar != null) {
            e45Var2 = e45Var;
            obj2 = s1pVar;
        } else {
            if (r1pVar instanceof q1p) {
                z35Var.h = null;
                z35Var.i = e45Var;
                z35Var.l = 2;
                e35Var = this.c;
                if (e35Var != null) {
                    s1pVar2 = new s1p(s35.b);
                } else {
                    s1pVar2 = new s1p(s35.b);
                }
                j(s1pVar2);
                if (s1pVar2 != vo6Var) {
                    e45Var2 = e45Var;
                    obj2 = s1pVar2;
                }
                return vo6Var;
            }
            s1pVar = new s1p(p35.b);
            e45Var2 = e45Var;
            obj2 = s1pVar;
        }
        v1pVar = (v1p) obj2;
        if (v1pVar instanceof s1p) {
            e45Var2.getClass();
            if (Intrinsics.f(((s1p) v1pVar).b, p35.b)) {
            }
        }
        ((m4w) e45Var2.d.f).a(Boolean.valueOf(z));
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, yk6 yk6Var) {
        a45 a45Var;
        if (yk6Var instanceof a45) {
            a45Var = (a45) yk6Var;
            int i = a45Var.j;
            if ((i & Level.ALL_INT) != 0) {
                a45Var.j = i - Level.ALL_INT;
            } else {
                a45Var = new a45(this, yk6Var);
            }
        } else {
            a45Var = new a45(this, yk6Var);
        }
        Object objA = a45Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a45Var.j;
        if (i2 == 0) {
            hzg.W(objA);
            a45Var.j = 1;
            objA = this.b.a(str, a45Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        o25 o25Var = (o25) objA;
        if (o25Var != null) {
            if (o25Var instanceof n25) {
                return e(((n25) o25Var).a);
            }
            if (o25Var instanceof m25) {
                return new s1p(q35.b);
            }
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, yk6 yk6Var) throws Throwable {
        b45 b45Var;
        if (yk6Var instanceof b45) {
            b45Var = (b45) yk6Var;
            int i = b45Var.j;
            if ((i & Level.ALL_INT) != 0) {
                b45Var.j = i - Level.ALL_INT;
            } else {
                b45Var = new b45(this, yk6Var);
            }
        } else {
            b45Var = new b45(this, yk6Var);
        }
        Object objB = b45Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b45Var.j;
        if (i2 == 0) {
            hzg.W(objB);
            b45Var.j = 1;
            objB = this.b.b(str, b45Var);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        r25 r25Var = (r25) objB;
        if (r25Var != null) {
            if (r25Var instanceof q25) {
                e35 e35Var = ((q25) r25Var).a;
                sb60 sb60Var = this.d;
                sb60Var.getClass();
                e35Var.getClass();
                ((ft4) sb60Var.c).invoke(e35Var);
                return e(e35Var.getPage());
            }
            if (r25Var instanceof p25) {
                return new s1p(s35.b);
            }
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(yk6 yk6Var) throws Throwable {
        c45 c45Var;
        e35.a newestCommentsFeedPostLink;
        e45 e45Var;
        v1p s1pVar;
        l25 page;
        if (yk6Var instanceof c45) {
            c45Var = (c45) yk6Var;
            int i = c45Var.k;
            if ((i & Level.ALL_INT) != 0) {
                c45Var.k = i - Level.ALL_INT;
            } else {
                c45Var = new c45(this, yk6Var);
            }
        } else {
            c45Var = new c45(this, yk6Var);
        }
        Object objG = c45Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c45Var.k;
        e35 e35Var = this.c;
        if (i2 == 0) {
            hzg.W(objG);
            if (e35Var == null || (newestCommentsFeedPostLink = e35Var.getNewestCommentsFeedPostLink()) == null) {
                c45Var.h = null;
                c45Var.k = 2;
                if (e35Var != null || (page = e35Var.getPage()) == null) {
                    s1pVar = new s1p(s35.b);
                } else {
                    s1pVar = e(page);
                }
                j(s1pVar);
                if (s1pVar != vo6Var) {
                    return s1pVar;
                }
            } else {
                String strM399getUrlSuffixtX02TgY = newestCommentsFeedPostLink.m399getUrlSuffixtX02TgY();
                c45Var.h = this;
                c45Var.k = 1;
                objG = g(strM399getUrlSuffixtX02TgY, c45Var);
                if (objG != vo6Var) {
                    e45Var = this;
                }
            }
            return vo6Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objG);
                return objG;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        e45Var = c45Var.h;
        hzg.W(objG);
        v1p v1pVar = (v1p) objG;
        e45Var.j(v1pVar);
        if (v1pVar != null) {
            return v1pVar;
        }
        c45Var.h = null;
        c45Var.k = 2;
        if (e35Var != null) {
            s1pVar = new s1p(s35.b);
        } else {
            s1pVar = new s1p(s35.b);
        }
        j(s1pVar);
        if (s1pVar != vo6Var) {
            return vo6Var;
        }
        return s1pVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(x35 x35Var, yk6 yk6Var) {
        d45 d45Var;
        if (yk6Var instanceof d45) {
            d45Var = (d45) yk6Var;
            int i = d45Var.k;
            if ((i & Level.ALL_INT) != 0) {
                d45Var.k = i - Level.ALL_INT;
            } else {
                d45Var = new d45(this, yk6Var);
            }
        } else {
            d45Var = new d45(this, yk6Var);
        }
        Object objF = d45Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = d45Var.k;
        if (i2 == 0) {
            hzg.W(objF);
            if (!((AtomicBoolean) this.d.h).getAndSet(false)) {
                return new s1p(r35.b);
            }
            String str = x35Var.a;
            d45Var.h = this;
            d45Var.k = 1;
            objF = f(str, d45Var);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = d45Var.h;
            hzg.W(objF);
        }
        this.j((v1p) objF);
        return objF;
    }

    public final void j(v1p v1pVar) {
        boolean z = false;
        if ((v1pVar instanceof u1p) && ((u1p) v1pVar).c != null) {
            z = true;
        }
        ((m4w) this.d.d).a(Boolean.valueOf(z));
    }
}
