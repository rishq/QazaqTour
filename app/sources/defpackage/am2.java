package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class am2 {
    public final int a;

    public am2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof am2) && this.a == ((am2) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(R.string.button_ok) + d6e.a(this.a, Integer.hashCode(R.string.error_log_in_failed_title) * 31, 31);
    }

    public final String toString() {
        return d6e.q(d6e.s(R.string.error_log_in_failed_title, this.a, "ErrorDialogState(errorTitleRes=", ", errorTextRes=", ", ctaTextRes="), ")", R.string.button_ok);
    }
}
