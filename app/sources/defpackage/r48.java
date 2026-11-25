package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r48 implements v48 {
    public final tfg a;
    public final bpy b = new bpy(R.string.trail_conditions_weather_sheet_precipitation_section_title);

    public r48(tfg tfgVar) {
        this.a = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r48) && this.a.equals(((r48) obj).a);
    }

    @Override // defpackage.v48
    public final bpy getTitle() {
        return this.b;
    }

    public final int hashCode() {
        return this.a.b.hashCode();
    }

    public final String toString() {
        return cy3.j(this.a, "Precipitation(days=", ")");
    }
}
