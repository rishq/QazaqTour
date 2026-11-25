package defpackage;

import android.net.Uri;
import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.video.upload.android.usecase.PrepareVideoUploadUseCase$NotAVideoException;
import com.qazaqtour.infra.video.upload.android.usecase.PrepareVideoUploadUseCase$VideoTooLongException;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m3r {
    public final hze a;
    public final vm6 b;

    public m3r(hze hzeVar, k3h k3hVar, vm6 vm6Var) {
        hzeVar.getClass();
        vm6Var.getClass();
        this.a = hzeVar;
        this.b = vm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Uri uri, String str, wh20 wh20Var, yk6 yk6Var) {
        j3r j3rVar;
        Object objB;
        if (yk6Var instanceof j3r) {
            j3rVar = (j3r) yk6Var;
            int i = j3rVar.m;
            if ((i & Level.ALL_INT) != 0) {
                j3rVar.m = i - Level.ALL_INT;
            } else {
                j3rVar = new j3r(this, yk6Var);
            }
        } else {
            j3rVar = new j3r(this, yk6Var);
        }
        Object obj = j3rVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = j3rVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            j3rVar.h = uri;
            j3rVar.i = str;
            j3rVar.j = wh20Var;
            j3rVar.m = 1;
            objB = this.b.b(uri, str, j3rVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wh20Var = j3rVar.j;
            str = j3rVar.i;
            uri = j3rVar.h;
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        return !(objB instanceof fct) ? new n3r(str, uri, (File) objB, wh20Var) : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Uri uri, String str, wh20 wh20Var, yk6 yk6Var) {
        k3r k3rVar;
        if (yk6Var instanceof k3r) {
            k3rVar = (k3r) yk6Var;
            int i = k3rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                k3rVar.j = i - Level.ALL_INT;
            } else {
                k3rVar = new k3r(this, yk6Var);
            }
        } else {
            k3rVar = new k3r(this, yk6Var);
        }
        Object obj = k3rVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = k3rVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        if (!wh20Var.f) {
            ect ectVar = gct.c;
            uri.getClass();
            return new fct(new PrepareVideoUploadUseCase$NotAVideoException(fbu.h(uri, "No video track in ")));
        }
        long j = wh20Var.a;
        long j2 = k3h.a;
        if (wu9.c(j, j2) > 0) {
            ect ectVar2 = gct.c;
            return new fct(new PrepareVideoUploadUseCase$VideoTooLongException(wh20Var, j2));
        }
        k3rVar.j = 1;
        Object objA = a(uri, str, wh20Var, k3rVar);
        return objA == obj2 ? obj2 : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Uri uri, String str, yk6 yk6Var) {
        l3r l3rVar;
        Object objA;
        if (yk6Var instanceof l3r) {
            l3rVar = (l3r) yk6Var;
            int i = l3rVar.l;
            if ((i & Level.ALL_INT) != 0) {
                l3rVar.l = i - Level.ALL_INT;
            } else {
                l3rVar = new l3r(this, yk6Var);
            }
        } else {
            l3rVar = new l3r(this, yk6Var);
        }
        Object obj = l3rVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = l3rVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            l3rVar.h = uri;
            l3rVar.i = str;
            l3rVar.l = 1;
            objA = this.a.a(uri, l3rVar);
            if (objA != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = l3rVar.i;
        uri = l3rVar.h;
        hzg.W(obj);
        objA = ((gct) obj).b;
        Throwable thB = gct.b(objA);
        if (thB != null) {
            return new fct(thB);
        }
        l3rVar.h = null;
        l3rVar.i = null;
        l3rVar.l = 2;
        Object objB = b(uri, str, (wh20) objA, l3rVar);
        return objB == obj2 ? obj2 : objB;
    }
}
