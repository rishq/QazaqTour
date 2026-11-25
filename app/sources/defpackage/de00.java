package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.model.rpc.response.TrailPhotoCollectionResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class de00 {
    public final sd00 a;
    public final be00 b;
    public final ba20 c;
    public final io6 d;

    public de00(sd00 sd00Var, be00 be00Var, ba20 ba20Var, io6 io6Var) {
        sd00Var.getClass();
        be00Var.getClass();
        ba20Var.getClass();
        io6Var.getClass();
        this.a = sd00Var;
        this.b = be00Var;
        this.c = ba20Var;
        this.d = io6Var;
    }

    public final ArrayList a(TrailPhotoCollectionResponse trailPhotoCollectionResponse) {
        trailPhotoCollectionResponse.getClass();
        List<pd00> photos = trailPhotoCollectionResponse.getPhotos();
        photos.getClass();
        ArrayList arrayList = new ArrayList();
        for (pd00 pd00Var : photos) {
            pd00Var.getClass();
            pd00 pd00Var2 = (pd00) c(pd00Var, true).e(null);
            if (pd00Var2 != null) {
                arrayList.add(pd00Var2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(boolean z, pd00 pd00Var, yk6 yk6Var) {
        ce00 ce00Var;
        pd00 pd00Var2;
        if (yk6Var instanceof ce00) {
            ce00Var = (ce00) yk6Var;
            int i = ce00Var.l;
            if ((i & Level.ALL_INT) != 0) {
                ce00Var.l = i - Level.ALL_INT;
            } else {
                ce00Var = new ce00(this, yk6Var);
            }
        } else {
            ce00Var = new ce00(this, yk6Var);
        }
        Object objK0 = ce00Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ce00Var.l;
        Continuation continuation = null;
        sd00 sd00Var = this.a;
        if (i2 == 0) {
            hzg.W(objK0);
            if (hzg.J(new Long(pd00Var.getLocalId()))) {
                sd00Var.e(z, null, pd00Var);
            } else {
                ce00Var.i = pd00Var;
                ce00Var.h = z;
                ce00Var.l = 1;
                objK0 = ln1.K0(sd00Var.c, new s1z(sd00Var, pd00Var, continuation, continuation, (byte) 6), ce00Var);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
                pd00Var2 = pd00Var;
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = ce00Var.h;
        pd00Var2 = ce00Var.i;
        hzg.W(objK0);
        pd00Var2.setLocalId(((Number) objK0).longValue());
        sd00Var.e(z, null, pd00Var2);
        return Unit.a;
    }

    public final vf3 c(pd00 pd00Var, boolean z) {
        pd00Var.getClass();
        cgu cguVar = new cgu(new a47(pd00Var, this, z, (Continuation) null));
        io6 io6Var = this.d;
        return cn1.j(p45.G(cguVar, io6Var), io6Var);
    }
}
