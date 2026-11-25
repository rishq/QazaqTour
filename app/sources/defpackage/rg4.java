package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rg4 implements tg4 {
    public static final rg4 a = new rg4();
    public static final bpy b = new bpy(R.string.navigator_no_offline_maps);
    public static final bpy c = new bpy(R.string.navigator_no_offline_maps_detail);
    public static final tfg d = isg.H(new String[0]);

    @Override // defpackage.tg4
    public final tfg a() {
        return d;
    }

    @Override // defpackage.tg4
    public final Integer b() {
        return Integer.valueOf(R.drawable.ic_download_with_background);
    }

    @Override // defpackage.tg4
    public final String c() {
        return "no-downloads";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof rg4);
    }

    @Override // defpackage.tg4
    public final cpy getDescription() {
        return c;
    }

    @Override // defpackage.tg4
    public final cpy getName() {
        return b;
    }

    public final int hashCode() {
        return 434941820;
    }

    public final String toString() {
        return "NoDownloads";
    }
}
