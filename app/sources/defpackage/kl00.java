package defpackage;

import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.model.rpc.response.MapCollectionResponse;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kl00 implements uin, ifw, dsy {
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;

    public /* synthetic */ kl00(ipk ipkVar, ByteBuffer byteBuffer, long j, int i) {
        this.b = ipkVar;
        this.d = byteBuffer;
        this.c = j;
        this.e = i;
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        ll00 ll00Var = (ll00) this.b;
        v710 v710Var = (v710) this.d;
        IAllTrailsService iAllTrailsService = ll00Var.b;
        String str = v710Var.b;
        long j = this.c;
        qgn<MapCollectionResponse> trailRecordingsBySortTypeByPage = iAllTrailsService.getTrailRecordingsBySortTypeByPage(j, "shallow", str, this.e);
        byte b = 2;
        ozz ozzVar = new ozz(new gl00(b), (byte) 6);
        trailRecordingsBySortTypeByPage.getClass();
        MapCollectionResponse mapCollectionResponse = (MapCollectionResponse) new qin(trailRecordingsBySortTypeByPage, ozzVar, (byte) 2).d();
        if (mapCollectionResponse.getErrors() == null && mapCollectionResponse.getMaps() != null) {
            List<b40> maps = mapCollectionResponse.getMaps();
            maps.getClass();
            List<b40> list = maps;
            s5k s5kVar = ll00Var.d;
            hvp hvpVar = new hvp("TrailTrackWorker", "handleMapListForTrail");
            try {
                Object objE = new vf3(new uk8(ll00Var, j, (byte) 3), (byte) 2).e(y9a.b);
                objE.getClass();
                ArrayList arrayList = new ArrayList((Collection) objE);
                for (b40 b40Var : list) {
                    if (b40Var.getUser() != null) {
                        wq10 user = b40Var.getUser();
                        user.getClass();
                        if (user.getRemoteId() == ll00Var.c.k.p()) {
                        }
                    }
                    b40 b40Var2 = (b40) qgn.t(arrayList).q(new ozz(new lqe(b40Var, b), (byte) 7)).e(null);
                    if (b40Var2 != null) {
                        arrayList.remove(b40Var2);
                    }
                    b40Var.setDetailLevel(0);
                    if (b40Var.getObstacles() != null) {
                        List<ggz> obstacles = b40Var.getObstacles();
                        if (obstacles == null) {
                            obstacles = y9a.b;
                        }
                        Iterator<ggz> it = obstacles.iterator();
                        while (it.hasNext()) {
                            it.next().setAttributeType(ggz.b.Obstacle);
                        }
                    }
                    s5kVar.a(hvpVar, b40Var.getLocalId());
                    ll00Var.f.b(b40Var);
                    b = 2;
                }
            } catch (Exception e) {
                y.b("TrailTrackWorker", "Failure reconciling maps for trail " + j, e);
            } finally {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    s5kVar.c(hvpVar, ((b40) it2.next()).getLocalId());
                }
            }
        }
        List<b40> maps2 = mapCollectionResponse.getMaps();
        qewVar.b(Integer.valueOf(maps2 != null ? maps2.size() : 0));
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        ll00 ll00Var = (ll00) this.b;
        v710 v710Var = (v710) this.d;
        System.currentTimeMillis();
        gvp gvpVar = new gvp("TrailTrackWorker", "getLocalRecordingsForTrailRemoteId");
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        new mgj(new anc(new z(aaaVar), qfj.INFO), w2l.t, true).f(gvpVar);
        v78 v78Var = ll00Var.a;
        ArrayList arrayListH = v78Var.p.h(this.e, this.c, v710Var);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListH) {
            if (!((ekk) obj).n) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(v78Var.k((ekk) it.next(), false));
        }
        ihnVar.c(arrayList2);
        ihnVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01df  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:109:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x0110  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:69:0x011d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0127  */
    /* JADX WARN: Code duplicated, block: B:72:0x0134  */
    /* JADX WARN: Code duplicated, block: B:75:0x014e  */
    /* JADX WARN: Code duplicated, block: B:79:0x015f  */
    /* JADX WARN: Code duplicated, block: B:83:0x017c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0184  */
    /* JADX WARN: Code duplicated, block: B:88:0x0194  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d9  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0108, code lost:
    
        if (r4 == 0) goto L107;
     */
    @Override // defpackage.dsy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            Method dump skipped, instruction units count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl00.run():void");
    }

    public /* synthetic */ kl00(ll00 ll00Var, long j, int i, v710 v710Var) {
        this.b = ll00Var;
        this.c = j;
        this.e = i;
        this.d = v710Var;
    }

    public /* synthetic */ kl00(ll00 ll00Var, long j, v710 v710Var, int i) {
        this.b = ll00Var;
        this.c = j;
        this.d = v710Var;
        this.e = i;
    }
}
