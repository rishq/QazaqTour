package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x62 implements u6l {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public x62(Context context, rg9 rg9Var) {
        this.a = (byte) 1;
        this.b = context.getApplicationContext();
        this.c = rg9Var;
    }

    @Override // defpackage.u6l
    public final s6l a(Object obj, int i, int i2, bbo bboVar) {
        fwc fwcVar;
        s6l s6lVarA;
        Uri uri;
        byte b = this.a;
        s6l s6lVarA2 = null;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                Uri uri2 = (Uri) obj;
                String strSubstring = uri2.toString().substring(22);
                jgn jgnVar = new jgn(uri2);
                AssetManager assetManager = (AssetManager) obj2;
                switch (((w62) obj3).a) {
                    case 0:
                        fwcVar = new fwc(assetManager, strSubstring, (byte) 0);
                        break;
                    default:
                        fwcVar = new fwc(assetManager, strSubstring, (byte) 1);
                        break;
                }
                return new s6l(jgnVar, fwcVar);
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) bboVar.c(qat.b);
                return new s6l(new jgn(num), new sg9(theme, theme != null ? theme.getResources() : ((Context) obj2).getResources(), (rg9) obj3, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                wgh wghVar = null;
                for (int i3 = 0; i3 < size; i3++) {
                    u6l u6lVar = (u6l) arrayList.get(i3);
                    if (u6lVar.b(obj) && (s6lVarA = u6lVar.a(obj, i, i2, bboVar)) != null) {
                        wghVar = s6lVarA.a;
                        arrayList2.add(s6lVarA.c);
                    }
                }
                if (arrayList2.isEmpty() || wghVar == null) {
                    return null;
                }
                return new s6l(wghVar, new rel(arrayList2, (ko40) obj3));
            case 3:
                Integer num2 = (Integer) obj;
                Resources resources = (Resources) obj3;
                try {
                    uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num2.intValue()) + '/' + resources.getResourceTypeName(num2.intValue()) + '/' + resources.getResourceEntryName(num2.intValue()));
                    break;
                } catch (Resources.NotFoundException e) {
                    if (Log.isLoggable("ResourceLoader", 5)) {
                        Log.w("ResourceLoader", "Received invalid resource id: " + num2, e);
                    }
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((u6l) obj2).a(uri, i, i2, bboVar);
            default:
                Uri uri3 = (Uri) obj;
                u6l u6lVar2 = (u6l) obj3;
                List<String> pathSegments = uri3.getPathSegments();
                if (pathSegments.size() == 1) {
                    try {
                        int i4 = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (i4 != 0) {
                            s6lVarA2 = u6lVar2.a(Integer.valueOf(i4), i, i2, bboVar);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri3);
                        }
                        return s6lVarA2;
                    } catch (NumberFormatException e2) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return s6lVarA2;
                        }
                        Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri3, e2);
                        return s6lVarA2;
                    }
                }
                if (pathSegments.size() != 2) {
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri3);
                    return null;
                }
                List<String> pathSegments2 = uri3.getPathSegments();
                Context context = (Context) obj2;
                int identifier = context.getResources().getIdentifier(pathSegments2.get(1), pathSegments2.get(0), context.getPackageName());
                if (identifier != 0) {
                    return u6lVar2.a(Integer.valueOf(identifier), i, i2, bboVar);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri3);
                return null;
        }
    }

    @Override // defpackage.u6l
    public final boolean b(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Uri uri = (Uri) obj;
                return Action.FILE_ATTRIBUTE.equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                return true;
            case 2:
                Iterator it = ((ArrayList) obj2).iterator();
                while (it.hasNext()) {
                    if (((u6l) it.next()).b(obj)) {
                        return true;
                    }
                }
                return false;
            case 3:
                return true;
            default:
                Uri uri2 = (Uri) obj;
                return "android.resource".equals(uri2.getScheme()) && ((Context) obj2).getPackageName().equals(uri2.getAuthority());
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.b).toArray()) + CoreConstants.CURLY_RIGHT;
            default:
                return super.toString();
        }
    }

    public x62(Resources resources, u6l u6lVar) {
        this.a = (byte) 3;
        this.c = resources;
        this.b = u6lVar;
    }

    public /* synthetic */ x62(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public x62(Context context, u6l u6lVar) {
        this.a = (byte) 4;
        this.b = context.getApplicationContext();
        this.c = u6lVar;
    }
}
