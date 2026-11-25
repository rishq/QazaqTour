package defpackage;

import android.view.View;
import com.userleap.internal.sessions.util.ViewRedactor;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class gm30 implements ViewRedactor {
    public final List b;

    public gm30(List list) {
        list.getClass();
        this.b = list;
    }

    @Override // com.userleap.internal.sessions.util.ViewRedactor
    public final boolean shouldRedact(View view) {
        view.getClass();
        List list = this.b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Class) it.next()).isInstance(view)) {
                return true;
            }
        }
        return false;
    }
}
