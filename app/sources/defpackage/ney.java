package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ney implements Iterable {
    public final ArrayList b = new ArrayList();
    public final Context c;

    public ney(Context context) {
        this.c = context;
    }

    public static ney k(Context context) {
        return new ney(context);
    }

    public final void d(mk1 mk1Var) {
        Intent supportParentActivityIntent = mk1Var.getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = o41.C(mk1Var);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.c.getPackageManager());
            }
            f(component);
            this.b.add(supportParentActivityIntent);
        }
    }

    public final void f(ComponentName componentName) {
        Context context = this.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        try {
            for (Intent intentD = o41.D(context, componentName); intentD != null; intentD = o41.D(context, intentD.getComponent())) {
                arrayList.add(size, intentD);
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final void l() {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            k530.f("No intents added to TaskStackBuilder; cannot startActivities");
            return;
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        this.c.startActivities(intentArr, null);
    }
}
