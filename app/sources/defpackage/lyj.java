package defpackage;

import com.qazaqtour.qazaqtour.ui.map.MapDownloadIndicatorView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lyj {
    public final mgl a;
    public final mgl b;
    public final mtk c;
    public final mtk d;
    public final mtk e;
    public final mtk f;
    public final mtk g;
    public int h;
    public final /* synthetic */ MapDownloadIndicatorView i;

    public lyj(MapDownloadIndicatorView mapDownloadIndicatorView) {
        this.i = mapDownloadIndicatorView;
        mgl mglVar = new mgl(myj.c);
        this.a = mglVar;
        mgl mglVar2 = new mgl(hyj.d);
        this.b = mglVar2;
        mtk mtkVarE = l3j.E(mglVar2);
        this.c = mtkVarE;
        this.d = l3j.E(ln1.H0(l3j.J(mtkVarE, new r3j((byte) 19))));
        this.e = l3j.E(ln1.H0(l3j.J(mtkVarE, new r3j((byte) 20))));
        this.f = l3j.E(ln1.H0(l3j.J(mtkVarE, new r3j((byte) 21))));
        this.g = l3j.E(ln1.H0(l3j.J(mtkVarE, new r3j((byte) 22))));
        if (mapDownloadIndicatorView.getLifecycleOwner() != null) {
            mglVar.e(mapDownloadIndicatorView.getLifecycleOwner(), new vs6(new gzh(this, (byte) 29), (byte) 3));
        }
    }
}
