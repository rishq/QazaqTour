package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class del extends eel {
    public final cpy a;
    public final cpy b;

    public del() {
        bpy bpyVar = new bpy(R.string.multi_day_segment_offline_state_title);
        bpy bpyVar2 = new bpy(R.string.multi_day_segments_offline);
        this.a = bpyVar;
        this.b = bpyVar2;
    }

    @Override // defpackage.eel
    public final int a() {
        return R.drawable.illustration_denali_tent;
    }

    @Override // defpackage.eel
    public final cpy b() {
        return this.b;
    }

    @Override // defpackage.eel
    public final cpy c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof del)) {
            return false;
        }
        del delVar = (del) obj;
        return this.a.equals(delVar.a) && this.b.equals(delVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(R.drawable.illustration_denali_tent) + rr4.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Offline(title=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", icon=");
        return d6e.q(sb, ")", R.drawable.illustration_denali_tent);
    }
}
