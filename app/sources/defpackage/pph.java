package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pph {
    public final i1r a;
    public final bpy b = new bpy(R.string.landmark_lens_first_time_user_title);
    public final bpy c = new bpy(R.string.landmark_lens_first_time_user_subtitle);
    public final a5r d = new a5r(new bpy(R.string.landmark_lens_first_time_user_primary_button));

    public pph(i1r i1rVar) {
        this.a = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pph) && this.a == ((pph) obj).a;
    }

    public final int hashCode() {
        i1r i1rVar = this.a;
        if (i1rVar == null) {
            return 0;
        }
        return i1rVar.hashCode();
    }

    public final String toString() {
        return "FirstTimeUserExperience(premiumBadge=" + this.a + ")";
    }
}
