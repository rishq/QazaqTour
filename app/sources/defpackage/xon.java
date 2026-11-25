package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xon implements yon {
    public static final xon a = new xon();
    public static final wnn b = wnn.WRONG_IDENTIFICATION;
    public static final int c = R.string.observation_report_issue_wrong_identification;
    public static final ron d = new ron(R.string.observation_report_issue_wrong_identification);

    @Override // defpackage.yon
    public final int a() {
        return c;
    }

    @Override // defpackage.yon
    public final ton b() {
        return d;
    }

    @Override // defpackage.yon
    public final wnn c() {
        return b;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof xon);
    }

    public final int hashCode() {
        return -791343864;
    }

    public final String toString() {
        return "WrongIdentification";
    }
}
