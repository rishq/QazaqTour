package defpackage;

import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;
import com.qazaqtour.qazaqtour.apiclient.ServiceUsersV4;
import com.qazaqtour.qazaqtour.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.j;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.gallery.GalleryPagerFragment;
import com.qazaqtour.qazaqtour.ui.photo.TrackDetailsPhotoFragment;
import com.qazaqtour.qazaqtour.ui.photo.UserPhotoFragment;
import com.qazaqtour.trails.gallery.ui.interop.TrailGalleryFragment;
import dagger.android.support.a;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xz7 implements p61 {
    public final dor A;
    public final dor B;
    public final dor C;
    public final dor D;
    public final dor E;
    public final dor F;
    public final dor G;
    public final dor H;
    public final dor I;
    public final /* synthetic */ byte b = 0;
    public final p28 c;
    public final dor d;
    public final dor e;
    public final dor f;
    public final dor g;
    public final dor h;
    public final dor i;
    public final dor j;
    public final dor k;
    public final dor l;
    public final dor m;
    public final dor n;
    public final dor o;
    public final dor p;
    public final dor q;
    public final dor r;
    public final dor s;
    public final dor t;
    public final dor u;
    public final dor v;
    public final Object w;
    public final Object x;
    public final Object y;
    public final dor z;

    public xz7(p28 p28Var, tx7 tx7Var, lx7 lx7Var, wku wkuVar) {
        this.c = p28Var;
        this.x = tx7Var;
        this.y = lx7Var;
        this.w = wkuVar;
        byte b = HttpConstants.CR;
        this.z = new kx7(p28Var, tx7Var, this, 0, b);
        this.d = il9.b(new kx7(p28Var, tx7Var, this, 4, b));
        this.e = gdw.a(new kx7(p28Var, tx7Var, this, 6, b));
        this.f = gdw.a(new kx7(p28Var, tx7Var, this, 5, b));
        this.g = il9.b(new kx7(p28Var, tx7Var, this, 3, b));
        this.h = il9.b(new kx7(p28Var, tx7Var, this, 2, b));
        this.i = il9.b(new kx7(p28Var, tx7Var, this, 8, b));
        this.j = il9.b(new kx7(p28Var, tx7Var, this, 7, b));
        this.A = new kx7(p28Var, tx7Var, this, 1, b);
        this.k = gdw.a(new kx7(p28Var, tx7Var, this, 11, b));
        this.l = gdw.a(new kx7(p28Var, tx7Var, this, 10, b));
        this.m = gdw.a(new kx7(p28Var, tx7Var, this, 13, b));
        this.n = gdw.a(new kx7(p28Var, tx7Var, this, 12, b));
        this.o = gdw.a(new kx7(p28Var, tx7Var, this, 14, b));
        this.p = gdw.a(new kx7(p28Var, tx7Var, this, 15, b));
        this.q = gdw.a(new kx7(p28Var, tx7Var, this, 16, b));
        this.r = il9.b(new kx7(p28Var, tx7Var, this, 18, b));
        this.s = il9.b(new kx7(p28Var, tx7Var, this, 19, b));
        this.t = gdw.a(new kx7(p28Var, tx7Var, this, 21, b));
        this.u = gdw.a(new kx7(p28Var, tx7Var, this, 20, b));
        this.v = gdw.a(new kx7(p28Var, tx7Var, this, 22, b));
        this.B = gdw.a(new kx7(p28Var, tx7Var, this, 23, b));
        this.C = gdw.a(new kx7(p28Var, tx7Var, this, 24, b));
        this.D = il9.b(new kx7(p28Var, tx7Var, this, 26, b));
        this.E = gdw.a(new kx7(p28Var, tx7Var, this, 25, b));
        this.F = gdw.a(new kx7(p28Var, tx7Var, this, 27, b));
        this.G = gdw.a(new kx7(p28Var, tx7Var, this, 17, b));
        this.H = gdw.a(new kx7(p28Var, tx7Var, this, 28, b));
        this.I = gdw.a(new kx7(p28Var, tx7Var, this, 9, b));
    }

    public k3l a() {
        p28 p28Var = this.c;
        return new k3l(new iee((ozq) p28Var.u3.get()), (wde) p28Var.Wa.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
    }

    public ga6 b() {
        p28 p28Var = this.c;
        return new ga6((h2r) p28Var.s4.get(), (g4y) p28Var.I3.get(), new xg8((ozq) p28Var.u3.get()));
    }

    public zyj c() {
        MapLayerMenuSheetFragment mapLayerMenuSheetFragment = (MapLayerMenuSheetFragment) this.x;
        p28 p28Var = this.c;
        hm2 hm2Var = (hm2) p28Var.U2.get();
        sfk sfkVar = (sfk) p28Var.E5.get();
        cgn cgnVar = (cgn) p28Var.Y4.get();
        v1k v1kVar = (v1k) p28Var.s5.get();
        j1k j1kVar = (j1k) p28Var.f5.get();
        xi50 xi50VarF0 = p28Var.f0();
        hm2Var.getClass();
        sfkVar.getClass();
        cgnVar.getClass();
        v1kVar.getClass();
        j1kVar.getClass();
        al5 al5Var = new al5();
        zyj zyjVar = new zyj(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, al5Var, null, xi50VarF0);
        mapLayerMenuSheetFragment.getLifecycle().a(new gd6(zyjVar, al5Var, (byte) 4));
        return zyjVar;
    }

    public xme d() {
        l9e l9eVar = (l9e) ((tx7) this.x).j.get();
        z9v z9vVar = (z9v) this.v.get();
        ofy ofyVar = (ofy) this.c.c3.get();
        l9eVar.getClass();
        z9vVar.getClass();
        ofyVar.getClass();
        return new xme(l9eVar, z9vVar, ofyVar);
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        dor dorVar = this.G;
        dor dorVar2 = this.F;
        dor dorVar3 = this.E;
        dor dorVar4 = this.D;
        dor dorVar5 = this.C;
        dor dorVar6 = this.B;
        dor dorVar7 = this.I;
        dor dorVar8 = this.A;
        dor dorVar9 = this.z;
        p28 p28Var = this.c;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                GalleryPagerFragment galleryPagerFragment = (GalleryPagerFragment) obj;
                galleryPagerFragment.b = ((i550) obj2).g();
                galleryPagerFragment.f = (a8e) p28Var.va.get();
                galleryPagerFragment.g = (t8k) p28Var.Z3.get();
                galleryPagerFragment.h = (sfk) p28Var.E5.get();
                galleryPagerFragment.i = (vyx) p28Var.W3.get();
                pl1 pl1VarA = xfg.a(9);
                pl1VarA.g(g5q.class, (rx7) dorVar9);
                pl1VarA.g(ihs.class, (rx7) dorVar8);
                pl1VarA.g(iet.class, (rx7) dorVar6);
                pl1VarA.g(mgt.class, (rx7) dorVar5);
                pl1VarA.g(art.class, (rx7) dorVar4);
                pl1VarA.g(net.class, (rx7) dorVar3);
                pl1VarA.g(xcp.class, (rx7) dorVar2);
                pl1VarA.g(b9y.class, (rx7) dorVar);
                pl1VarA.g(ncq.class, (rx7) dorVar7);
                galleryPagerFragment.j = new el20(pl1VarA.d(true));
                break;
            case 1:
                MapLayerMenuSheetFragment mapLayerMenuSheetFragment = (MapLayerMenuSheetFragment) obj;
                a.a(mapLayerMenuSheetFragment, p28Var.N());
                pl1 pl1VarA2 = xfg.a(11);
                pl1VarA2.g(g5q.class, (e08) obj2);
                pl1VarA2.g(ihs.class, (e08) dorVar9);
                pl1VarA2.g(iet.class, (e08) dorVar8);
                pl1VarA2.g(mgt.class, (e08) dorVar6);
                pl1VarA2.g(art.class, (e08) dorVar5);
                pl1VarA2.g(net.class, (e08) dorVar4);
                pl1VarA2.g(xcp.class, (e08) dorVar3);
                pl1VarA2.g(b9y.class, (e08) dorVar2);
                pl1VarA2.g(g0k.class, (e08) dorVar);
                pl1VarA2.g(j.class, (e08) this.H);
                pl1VarA2.g(f7k.class, (e08) dorVar7);
                mapLayerMenuSheetFragment.viewModelFactory = new el20(pl1VarA2.d(true));
                mapLayerMenuSheetFragment.telemetry = (ofy) p28Var.c3.get();
                mapLayerMenuSheetFragment.b = (g08) this.v.get();
                mapLayerMenuSheetFragment.c = (u8h) p28Var.p4.get();
                mapLayerMenuSheetFragment.j = (baw) p28Var.S8.get();
                mapLayerMenuSheetFragment.l = p28Var.i1();
                mapLayerMenuSheetFragment.m = new euw(p28Var.c.b, (hm2) p28Var.U2.get(), (v1k) p28Var.s5.get(), p28Var.h1());
                mapLayerMenuSheetFragment.n = new aa9((hz0) p28Var.T2.get(), (byte) 1);
                mapLayerMenuSheetFragment.o = new qhf((mlw) p28Var.H5.get(), a(), (tfj) p28Var.D2.get());
                mapLayerMenuSheetFragment.p = (kpe) p28Var.kc.get();
                break;
            case 2:
                TrackDetailsPhotoFragment trackDetailsPhotoFragment = (TrackDetailsPhotoFragment) obj;
                trackDetailsPhotoFragment.b = ((ko40) obj2).j();
                trackDetailsPhotoFragment.q = (sfk) p28Var.E5.get();
                trackDetailsPhotoFragment.r = (hm2) p28Var.k3.get();
                pl1 pl1VarA3 = xfg.a(9);
                pl1VarA3.g(g5q.class, (k28) dorVar9);
                pl1VarA3.g(ihs.class, (k28) dorVar8);
                pl1VarA3.g(iet.class, (k28) dorVar6);
                pl1VarA3.g(mgt.class, (k28) dorVar5);
                pl1VarA3.g(art.class, (k28) dorVar4);
                pl1VarA3.g(net.class, (k28) dorVar3);
                pl1VarA3.g(xcp.class, (k28) dorVar2);
                pl1VarA3.g(b9y.class, (k28) dorVar);
                pl1VarA3.g(ncq.class, (k28) dorVar7);
                trackDetailsPhotoFragment.s = new el20(pl1VarA3.d(true));
                trackDetailsPhotoFragment.t = (hz0) p28Var.T2.get();
                break;
            case 3:
                TrailGalleryFragment trailGalleryFragment = (TrailGalleryFragment) obj;
                lx7 lx7Var = (lx7) obj2;
                a.a(trailGalleryFragment, lx7Var.b());
                pl1 pl1VarA4 = xfg.a(12);
                pl1VarA4.g(g5q.class, lx7Var.o);
                pl1VarA4.g(ihs.class, lx7Var.r);
                pl1VarA4.g(iet.class, lx7Var.s);
                pl1VarA4.g(mgt.class, lx7Var.t);
                pl1VarA4.g(art.class, lx7Var.u);
                pl1VarA4.g(net.class, lx7Var.w);
                pl1VarA4.g(xcp.class, lx7Var.x);
                pl1VarA4.g(b9y.class, lx7Var.D);
                pl1VarA4.g(fs6.class, lx7Var.G);
                pl1VarA4.g(dms.class, lx7Var.I);
                pl1VarA4.g(z9e.class, (kx7) dorVar9);
                pl1VarA4.g(c8z.class, (kx7) dorVar8);
                trailGalleryFragment.viewModelFactory = new el20(pl1VarA4.d(true));
                trailGalleryFragment.telemetry = (ofy) p28Var.c3.get();
                trailGalleryFragment.b = (aqu) dorVar7.get();
                tx7 tx7Var = (tx7) this.x;
                trailGalleryFragment.c = (nbe) tx7Var.k.get();
                trailGalleryFragment.d = (lce) tx7Var.g.get();
                trailGalleryFragment.e = (s0o) p28Var.N3.get();
                trailGalleryFragment.f = new gwe(p28Var.O1(), p28Var.N1(), (ofy) p28Var.c3.get());
                trailGalleryFragment.g = p28Var.O1();
                trailGalleryFragment.h = p28Var.N1();
                break;
            default:
                UserPhotoFragment userPhotoFragment = (UserPhotoFragment) obj;
                userPhotoFragment.b = ((ko40) obj2).j();
                userPhotoFragment.u = (z420) p28Var.j4.get();
                userPhotoFragment.v = (ba20) p28Var.U3.get();
                IQazaqTourService iQazaqTourService = (IQazaqTourService) p28Var.T3.get();
                iQazaqTourService.getClass();
                ServiceUsersV4 serviceUsersV4 = (ServiceUsersV4) p28Var.Z5.get();
                serviceUsersV4.getClass();
                userPhotoFragment.w = new vyi(iQazaqTourService, serviceUsersV4, p28Var.D2(), p28Var.f1(), (byte) 1);
                userPhotoFragment.x = (hm2) p28Var.k3.get();
                userPhotoFragment.y = (hz0) p28Var.T2.get();
                pl1 pl1VarA5 = xfg.a(9);
                pl1VarA5.g(g5q.class, (k28) dorVar9);
                pl1VarA5.g(ihs.class, (k28) dorVar8);
                pl1VarA5.g(iet.class, (k28) dorVar6);
                pl1VarA5.g(mgt.class, (k28) dorVar5);
                pl1VarA5.g(art.class, (k28) dorVar4);
                pl1VarA5.g(net.class, (k28) dorVar3);
                pl1VarA5.g(xcp.class, (k28) dorVar2);
                pl1VarA5.g(b9y.class, (k28) dorVar);
                pl1VarA5.g(ncq.class, (k28) dorVar7);
                userPhotoFragment.z = new el20(pl1VarA5.d(true));
                break;
        }
    }

    public xz7(p28 p28Var, i550 i550Var, vs5 vs5Var, vo5 vo5Var) {
        this.c = p28Var;
        this.y = i550Var;
        this.w = vo5Var;
        this.x = vs5Var;
        byte b = 22;
        this.d = gdw.a(new rx7(p28Var, this, 1, b));
        this.e = gdw.a(new rx7(p28Var, this, 2, b));
        this.f = gdw.a(new rx7(p28Var, this, 3, b));
        this.g = gdw.a(new rx7(p28Var, this, 4, b));
        this.h = gdw.a(new rx7(p28Var, this, 5, b));
        this.i = gdw.a(new rx7(p28Var, this, 6, b));
        this.j = gdw.a(new rx7(p28Var, this, 7, b));
        this.k = gdw.a(new rx7(p28Var, this, 8, b));
        this.z = new rx7(p28Var, this, 0, b);
        this.l = gdw.a(new rx7(p28Var, this, 10, b));
        this.m = gdw.a(new rx7(p28Var, this, 11, b));
        this.A = new rx7(p28Var, this, 9, b);
        this.B = new rx7(p28Var, this, 12, b);
        this.C = new rx7(p28Var, this, 13, b);
        this.D = new rx7(p28Var, this, 14, b);
        this.n = gdw.a(new rx7(p28Var, this, 16, b));
        this.E = new rx7(p28Var, this, 15, b);
        this.F = new rx7(p28Var, this, 17, b);
        this.o = gdw.a(new rx7(p28Var, this, 19, b));
        this.p = gdw.a(new rx7(p28Var, this, 20, b));
        this.q = gdw.a(new rx7(p28Var, this, 21, b));
        this.r = gdw.a(new rx7(p28Var, this, b, b));
        this.s = gdw.a(new rx7(p28Var, this, 23, b));
        this.G = new rx7(p28Var, this, 18, b);
        this.H = new rx7(p28Var, this, 25, b);
        this.t = gdw.a(new rx7(p28Var, this, 26, b));
        this.u = gdw.a(new rx7(p28Var, this, 27, b));
        this.v = gdw.a(new rx7(p28Var, this, 28, b));
        this.I = new rx7(p28Var, this, 24, b);
    }

    public xz7(p28 p28Var, ko40 ko40Var, usu usuVar, vo5 vo5Var) {
        this.c = p28Var;
        this.y = ko40Var;
        this.w = vo5Var;
        this.x = usuVar;
        byte b = 15;
        this.d = gdw.a(new k28(p28Var, this, 1, b));
        this.e = gdw.a(new k28(p28Var, this, 2, b));
        this.f = gdw.a(new k28(p28Var, this, 3, b));
        this.g = gdw.a(new k28(p28Var, this, 4, b));
        this.h = gdw.a(new k28(p28Var, this, 5, b));
        this.i = gdw.a(new k28(p28Var, this, 6, b));
        this.j = gdw.a(new k28(p28Var, this, 7, b));
        this.k = gdw.a(new k28(p28Var, this, 8, b));
        this.z = new k28(p28Var, this, 0, b);
        this.l = gdw.a(new k28(p28Var, this, 10, b));
        this.m = gdw.a(new k28(p28Var, this, 11, b));
        this.A = new k28(p28Var, this, 9, b);
        this.B = new k28(p28Var, this, 12, b);
        this.C = new k28(p28Var, this, 13, b);
        this.D = new k28(p28Var, this, 14, b);
        this.n = gdw.a(new k28(p28Var, this, 16, b));
        this.E = new k28(p28Var, this, b, b);
        this.F = new k28(p28Var, this, 17, b);
        this.o = gdw.a(new k28(p28Var, this, 19, b));
        this.p = gdw.a(new k28(p28Var, this, 20, b));
        this.q = gdw.a(new k28(p28Var, this, 21, b));
        this.r = gdw.a(new k28(p28Var, this, 22, b));
        this.s = gdw.a(new k28(p28Var, this, 23, b));
        this.G = new k28(p28Var, this, 18, b);
        this.t = il9.b(new k28(p28Var, this, 25, b));
        this.u = gdw.a(new k28(p28Var, this, 26, b));
        this.v = gdw.a(new k28(p28Var, this, 27, b));
        this.H = gdw.a(new k28(p28Var, this, 28, b));
        this.I = new k28(p28Var, this, 24, b);
    }

    public xz7(p28 p28Var, ko40 ko40Var, ypu ypuVar, vo5 vo5Var) {
        this.c = p28Var;
        this.y = ko40Var;
        this.w = vo5Var;
        this.x = ypuVar;
        byte b = 8;
        this.d = gdw.a(new k28(p28Var, this, 1, b));
        this.e = gdw.a(new k28(p28Var, this, 2, b));
        this.f = gdw.a(new k28(p28Var, this, 3, b));
        this.g = gdw.a(new k28(p28Var, this, 4, b));
        this.h = gdw.a(new k28(p28Var, this, 5, b));
        this.i = gdw.a(new k28(p28Var, this, 6, b));
        this.j = gdw.a(new k28(p28Var, this, 7, b));
        this.k = gdw.a(new k28(p28Var, this, b, b));
        this.z = new k28(p28Var, this, 0, b);
        this.l = gdw.a(new k28(p28Var, this, 10, b));
        this.m = gdw.a(new k28(p28Var, this, 11, b));
        this.A = new k28(p28Var, this, 9, b);
        this.B = new k28(p28Var, this, 12, b);
        this.C = new k28(p28Var, this, 13, b);
        this.D = new k28(p28Var, this, 14, b);
        this.n = gdw.a(new k28(p28Var, this, 16, b));
        this.E = new k28(p28Var, this, 15, b);
        this.F = new k28(p28Var, this, 17, b);
        this.o = gdw.a(new k28(p28Var, this, 19, b));
        this.p = gdw.a(new k28(p28Var, this, 20, b));
        this.q = gdw.a(new k28(p28Var, this, 21, b));
        this.r = gdw.a(new k28(p28Var, this, 22, b));
        this.s = gdw.a(new k28(p28Var, this, 23, b));
        this.G = new k28(p28Var, this, 18, b);
        this.t = il9.b(new k28(p28Var, this, 25, b));
        this.u = gdw.a(new k28(p28Var, this, 26, b));
        this.v = gdw.a(new k28(p28Var, this, 27, b));
        this.H = gdw.a(new k28(p28Var, this, 28, b));
        this.I = new k28(p28Var, this, 24, b);
    }

    public xz7(p28 p28Var, us5 us5Var, MapLayerMenuSheetFragment mapLayerMenuSheetFragment) {
        this.c = p28Var;
        this.w = us5Var;
        this.x = mapLayerMenuSheetFragment;
        byte b = 2;
        this.d = gdw.a(new e08(p28Var, this, 1, b));
        this.e = gdw.a(new e08(p28Var, this, b, b));
        this.f = gdw.a(new e08(p28Var, this, 3, b));
        this.g = gdw.a(new e08(p28Var, this, 4, b));
        this.h = gdw.a(new e08(p28Var, this, 5, b));
        this.y = new e08(p28Var, this, 0, b);
        this.i = gdw.a(new e08(p28Var, this, 7, b));
        this.j = gdw.a(new e08(p28Var, this, 8, b));
        this.z = new e08(p28Var, this, 6, b);
        this.A = new e08(p28Var, this, 9, b);
        this.B = new e08(p28Var, this, 10, b);
        this.C = new e08(p28Var, this, 11, b);
        this.k = gdw.a(new e08(p28Var, this, 13, b));
        this.D = new e08(p28Var, this, 12, b);
        this.E = new e08(p28Var, this, 14, b);
        this.l = gdw.a(new e08(p28Var, this, 16, b));
        this.m = gdw.a(new e08(p28Var, this, 17, b));
        this.n = gdw.a(new e08(p28Var, this, 18, b));
        this.o = gdw.a(new e08(p28Var, this, 19, b));
        this.p = gdw.a(new e08(p28Var, this, 20, b));
        this.F = new e08(p28Var, this, 15, b);
        this.q = gdw.a(new e08(p28Var, this, 22, b));
        this.G = new e08(p28Var, this, 21, b);
        this.H = new e08(p28Var, this, 23, b);
        this.r = gdw.a(new e08(p28Var, this, 26, b));
        this.s = gdw.a(p28Var.C9);
        this.t = gdw.a(new e08(p28Var, this, 25, b));
        this.I = new e08(p28Var, this, 24, b);
        this.u = il9.b(new e08(p28Var, this, 28, b));
        this.v = gdw.a(new e08(p28Var, this, 27, b));
    }
}
