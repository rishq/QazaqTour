package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cel extends eel {
    public final cpy a;
    public final cpy b;

    public cel() {
        bpy bpyVar = new bpy(R.string.multi_day_segment_error_state_lets_try_again_title);
        bpy bpyVar2 = new bpy(R.string.multi_day_segments_error);
        this.a = bpyVar;
        this.b = bpyVar2;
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
        if (!(obj instanceof cel)) {
            return false;
        }
        cel celVar = (cel) obj;
        return this.a.equals(celVar.a) && this.b.equals(celVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(R.drawable.illustration_denali_tent) + rr4.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Error(title=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", icon=");
        return d6e.q(sb, ")", R.drawable.illustration_denali_tent);
    }
}
