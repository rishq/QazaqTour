package defpackage;

import ch.qos.logback.core.joran.action.ActionConst;
import com.qazaqtour.qazaqtour.ui.map.MapDownloadIndicatorView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class oyj {
    public final kyj a(boolean z) {
        if (equals(myj.c)) {
            return hyj.d;
        }
        if (!(this instanceof nyj)) {
            if (equals(myj.a)) {
                return fyj.d;
            }
            if (equals(myj.b)) {
                return gyj.d;
            }
            k530.a();
            return null;
        }
        float f = ((nyj) this).a;
        if (f == 0.0f) {
            return z ? jyj.d : eyj.d;
        }
        int i = MapDownloadIndicatorView.n;
        float f2 = (f * 0.8119658f) + 0.12820514f;
        if (f2 >= 0.94017094f) {
            f2 = 1.0f;
        }
        return new iyj(f2);
    }

    public String toString() {
        if (equals(myj.a)) {
            return "COMPLETE";
        }
        if (equals(myj.b)) {
            return "ERROR";
        }
        if (this instanceof nyj) {
            return super.toString();
        }
        if (equals(myj.c)) {
            return ActionConst.NULL;
        }
        k530.a();
        return null;
    }
}
