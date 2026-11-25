package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.feature.auth.domain.RestoreAuthBackupFailure;
import com.google.android.gms.auth.blockstore.RetrieveBytesRequest;
import com.google.android.gms.auth.blockstore.RetrieveBytesResponse;
import com.google.android.gms.common.Feature;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xf2 implements rf2 {
    public final wq30 a;
    public final ofy b;
    public final xp30 c;
    public final ch2 d;
    public final tb60 e;
    public final io6 f;
    public final oil g;
    public final t9h h;

    public xf2(wq30 wq30Var, ofy ofyVar, xp30 xp30Var, ch2 ch2Var, tb60 tb60Var, io6 io6Var) {
        wq30Var.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.a = wq30Var;
        this.b = ofyVar;
        this.c = xp30Var;
        this.d = ch2Var;
        this.e = tb60Var;
        this.f = io6Var;
        this.g = uq50.f();
        this.h = al6.L(u8h.d, new y92((byte) 6));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.rf2
    public final Object a(yk6 yk6Var) {
        sf2 sf2Var;
        if (yk6Var instanceof sf2) {
            sf2Var = (sf2) yk6Var;
            int i = sf2Var.j;
            if ((i & Level.ALL_INT) != 0) {
                sf2Var.j = i - Level.ALL_INT;
            } else {
                sf2Var = new sf2(this, yk6Var);
            }
        } else {
            sf2Var = new sf2(this, yk6Var);
        }
        Object obj = sf2Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sf2Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            x61 x61Var = new x61(this, null);
            sf2Var.j = 1;
            if (ln1.K0(this.f, x61Var, sf2Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.rf2
    public final Object b(Continuation continuation) {
        wf2 wf2Var;
        if (continuation instanceof wf2) {
            wf2Var = (wf2) continuation;
            int i = wf2Var.j;
            if ((i & Level.ALL_INT) != 0) {
                wf2Var.j = i - Level.ALL_INT;
            } else {
                wf2Var = new wf2(this, (yk6) continuation);
            }
        } else {
            wf2Var = new wf2(this, (yk6) continuation);
        }
        Object objK0 = wf2Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wf2Var.j;
        Continuation continuation2 = null;
        if (i2 == 0) {
            hzg.W(objK0);
            gw gwVar = new gw(this, continuation2, (byte) 7);
            wf2Var.j = 1;
            objK0 = ln1.K0(this.f, gwVar, wf2Var);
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
    @Override // defpackage.rf2
    public final Object c(yk6 yk6Var) {
        tf2 tf2Var;
        if (yk6Var instanceof tf2) {
            tf2Var = (tf2) yk6Var;
            int i = tf2Var.j;
            if ((i & Level.ALL_INT) != 0) {
                tf2Var.j = i - Level.ALL_INT;
            } else {
                tf2Var = new tf2(this, yk6Var);
            }
        } else {
            tf2Var = new tf2(this, yk6Var);
        }
        Object obj = tf2Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tf2Var.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yu1 yu1Var = new yu1(this, continuation, (byte) 15);
            tf2Var.j = 1;
            if (ln1.K0(this.f, yu1Var, tf2Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object d(yk6 yk6Var) {
        uf2 uf2Var;
        Object fctVar;
        xf2 xf2Var;
        byte[] bArr;
        if (yk6Var instanceof uf2) {
            uf2Var = (uf2) yk6Var;
            int i = uf2Var.k;
            if ((i & Level.ALL_INT) != 0) {
                uf2Var.k = i - Level.ALL_INT;
            } else {
                uf2Var = new uf2(this, yk6Var);
            }
        } else {
            uf2Var = new uf2(this, yk6Var);
        }
        Object objK = uf2Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = uf2Var.k;
        try {
            if (i2 == 0) {
                hzg.W(objK);
                ect ectVar = gct.c;
                new ArrayList();
                List listC = a.c("qazaqtour_user_backup_data");
                cn1.y(listC, "Keys cannot be set to null");
                RetrieveBytesRequest retrieveBytesRequest = new RetrieveBytesRequest(listC, false);
                wq30 wq30Var = this.a;
                wq30Var.getClass();
                fey feyVarBuilder = gey.builder();
                feyVarBuilder.c = new Feature[]{nr30.d};
                feyVarBuilder.a = new ug10((Object) wq30Var, (Object) retrieveBytesRequest, (byte) 23);
                feyVarBuilder.b = false;
                feyVarBuilder.d = (short) 1668;
                Task taskDoRead = wq30Var.doRead(feyVarBuilder.a());
                taskDoRead.getClass();
                uf2Var.h = this;
                uf2Var.k = 1;
                objK = yg8.k(taskDoRead, uf2Var);
                if (objK == vo6Var) {
                    return vo6Var;
                }
                xf2Var = this;
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf2Var = uf2Var.h;
                hzg.W(objK);
            }
            RetrieveBytesResponse.BlockstoreData blockstoreData = (RetrieveBytesResponse.BlockstoreData) Collections.unmodifiableMap(((RetrieveBytesResponse) objK).d).get("qazaqtour_user_backup_data");
            if (blockstoreData == null || (bArr = blockstoreData.b) == null) {
                throw new IllegalStateException("No backup data found for key: qazaqtour_user_backup_data");
            }
            tfj.i(xf2Var.b.a(), "AuthBackupRepository", "Decoding backup data [" + bArr.length + " bytes]...", null, 12);
            fctVar = (iz2) xf2Var.h.b(iz2.Companion.serializer(), new String(bArr, Charsets.UTF_8));
            ect ectVar2 = gct.c;
            Throwable thB = gct.b(fctVar);
            if (thB != null) {
                tfj.k(this.b.a(), "AuthBackupRepository", "Failed to retrieve user authentication backup", thB, null, luv.b(pfj.a), 8);
            }
            return fctVar;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object e(iz2 iz2Var, yk6 yk6Var) {
        vf2 vf2Var;
        Object objA;
        Throwable th;
        iz2 iz2Var2;
        Object obj;
        Throwable th2;
        iz2 iz2Var3 = iz2Var;
        if (yk6Var instanceof vf2) {
            vf2Var = (vf2) yk6Var;
            int i = vf2Var.m;
            if ((i & Level.ALL_INT) != 0) {
                vf2Var.m = i - Level.ALL_INT;
            } else {
                vf2Var = new vf2(this, yk6Var);
            }
        } else {
            vf2Var = new vf2(this, yk6Var);
        }
        Object obj2 = vf2Var.k;
        Object obj3 = vo6.COROUTINE_SUSPENDED;
        int i2 = vf2Var.m;
        ofy ofyVar = this.b;
        if (i2 == 0) {
            hzg.W(obj2);
            tfj.b(ofyVar.a(), "AuthBackupRepository", "Restoring user authentication from backup data...", null, 12);
            iz2Var3.getClass();
            fr10 fr10Var = new fr10(iz2Var3.a, iz2Var3.b, iz2Var3.c, iz2Var3.d, iz2Var3.e, iz2Var3.f);
            vf2Var.h = iz2Var3;
            vf2Var.m = 1;
            objA = this.d.a(fr10Var, vf2Var);
            if (objA != obj3) {
            }
            return obj3;
        }
        if (i2 == 1) {
            iz2Var3 = vf2Var.h;
            hzg.W(obj2);
            objA = ((gct) obj2).b;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            th2 = vf2Var.j;
            obj = vf2Var.i;
            iz2Var2 = vf2Var.h;
            hzg.W(obj2);
        }
        th = th2;
        objA = obj;
        iz2Var3 = iz2Var2;
        tfj.k(ofyVar.a(), "AuthBackupRepository", "Failed to restore user authentication backup: " + iz2Var3, th, null, luv.b(pfj.a), 8);
        return objA;
        Throwable thB = gct.b(objA);
        if (thB != null) {
            if (thB instanceof RestoreAuthBackupFailure.InvalidBackupData) {
                vf2Var.h = iz2Var3;
                vf2Var.i = objA;
                vf2Var.j = thB;
                vf2Var.m = 2;
                if (c(vf2Var) != obj3) {
                    iz2Var2 = iz2Var3;
                    obj = objA;
                    th2 = thB;
                    th = th2;
                    objA = obj;
                    iz2Var3 = iz2Var2;
                }
                return obj3;
            }
            if (thB instanceof RestoreAuthBackupFailure.FailedMeRequest) {
                nm2 nm2Var = ((RestoreAuthBackupFailure.FailedMeRequest) thB).b;
                nm2.Companion.getClass();
                ((hz0) this.e.c).b(new ndj(im2.b(nm2Var), "persistent_auth_failure", cp0.Auto));
            }
            th = thB;
            tfj.k(ofyVar.a(), "AuthBackupRepository", "Failed to restore user authentication backup: " + iz2Var3, th, null, luv.b(pfj.a), 8);
        }
        return objA;
    }
}
