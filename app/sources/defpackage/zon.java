package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zon implements cqn {
    public static final zon a = new zon();
    public static final vjf b = new vjf();
    public static final bpy c = new bpy(R.string.observation_waiting_for_signal);
    public static final bpy d = new bpy(R.string.observation_waiting_for_signal_details);
    public static final z4r e = new z4r(new bpy(R.string.got_it), new bpy(R.string.observation_dismiss_modal_click_action), null, false, true);
    public static final o7v f = new o7v(new bpy(R.string.delete), new bpy(R.string.observation_delete_scan_click_action), true);

    @Override // defpackage.cqn
    public final bpy a() {
        return d;
    }

    @Override // defpackage.cqn
    public final z4r b() {
        return e;
    }

    @Override // defpackage.cqn
    public final i1r c() {
        return null;
    }

    @Override // defpackage.cqn
    public final o7v d() {
        return f;
    }

    @Override // defpackage.cqn
    public final yjf e() {
        return b;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof zon);
    }

    @Override // defpackage.cqn
    public final cpy getDescription() {
        return null;
    }

    @Override // defpackage.cqn
    public final bpy getTitle() {
        return c;
    }

    public final int hashCode() {
        return 73707082;
    }

    public final String toString() {
        return "OfflineLogbook";
    }
}
