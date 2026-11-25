package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iqv {
    public final SessionConfiguration a;

    public iqv(int i, ArrayList arrayList, dmv dmvVar, d24 d24Var) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((OutputConfiguration) ((ueo) it.next()).a.a());
        }
        SessionConfiguration sessionConfiguration = new SessionConfiguration(i, arrayList2, dmvVar, d24Var);
        this.a = sessionConfiguration;
        List<OutputConfiguration> outputConfigurations = sessionConfiguration.getOutputConfigurations();
        ArrayList arrayList3 = new ArrayList(outputConfigurations.size());
        for (OutputConfiguration outputConfiguration : outputConfigurations) {
            arrayList3.add(outputConfiguration == null ? null : new ueo(Build.VERSION.SDK_INT >= 33 ? new xeo(outputConfiguration) : new weo(new veo(outputConfiguration))));
        }
        Collections.unmodifiableList(arrayList3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iqv)) {
            return false;
        }
        return this.a.equals(((iqv) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
