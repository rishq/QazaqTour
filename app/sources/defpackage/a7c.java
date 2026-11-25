package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a7c implements r2k {
    public final l3x b;
    public final eba c;
    public final bpy d;
    public final uiy e;
    public final i1r f;
    public final bpy g;
    public final i1r h;

    public a7c(i1r i1rVar) {
        bpy bpyVar = new bpy(R.string.landmark_lens_offline_download_button_title);
        w8g w8gVar = new w8g(R.drawable.ic_landmark_download);
        zfx.b.getClass();
        l3x l3xVar = new l3x(w8gVar, new fp9(y29.o));
        mx8 mx8Var = mx8.a;
        eba ebaVar = new eba();
        bpy bpyVar2 = new bpy(R.string.landmark_lens_offline_download_header);
        uiy uiyVar = uiy.Size100;
        uiyVar.getClass();
        this.b = l3xVar;
        this.c = ebaVar;
        this.d = bpyVar2;
        this.e = uiyVar;
        this.f = i1rVar;
        this.g = bpyVar;
        this.h = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a7c) && this.h == ((a7c) obj).h;
    }

    public final int hashCode() {
        i1r i1rVar = this.h;
        if (i1rVar == null) {
            return 0;
        }
        return i1rVar.hashCode();
    }

    @Override // defpackage.r2k
    public final ith toLayerMenuItemViewState(boolean z, boolean z2) {
        i1r i1rVar = this.f;
        return new dth((o3x) this.b, (cpy) this.d, (cpy) this.g, (cpy) null, this.e, (jba) this.c, false, (gth) null, true, true, true, 0, i1rVar != null ? new hpe(i1rVar) : gpe.a, 384);
    }

    public final String toString() {
        return "OfflineLandmarks(badge=" + this.h + ")";
    }
}
