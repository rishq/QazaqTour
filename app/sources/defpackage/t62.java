package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.net.Uri;
import android.provider.ContactsContract;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class t62 implements n78 {
    public final /* synthetic */ byte b;
    public Object c;
    public final Comparable d;
    public final Object e;

    public /* synthetic */ t62(byte b, Comparable comparable, Object obj) {
        this.b = b;
        this.e = obj;
        this.d = comparable;
    }

    @Override // defpackage.n78
    public final c98 b() {
        switch (this.b) {
            case 0:
                break;
        }
        return c98.LOCAL;
    }

    @Override // defpackage.n78
    public final void c() {
        switch (this.b) {
            case 0:
                Object obj = this.c;
                if (obj != null) {
                    try {
                        g(obj);
                    } catch (IOException unused) {
                        return;
                    }
                    break;
                }
                break;
            default:
                Object obj2 = this.c;
                if (obj2 != null) {
                    try {
                        g(obj2);
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // defpackage.n78
    public final void cancel() {
        byte b = this.b;
    }

    @Override // defpackage.n78
    public final void d(o5r o5rVar, m78 m78Var) {
        byte b = this.b;
        Object obj = this.e;
        Comparable comparable = this.d;
        switch (b) {
            case 0:
                try {
                    Object objH = h((AssetManager) obj, (String) comparable);
                    this.c = objH;
                    m78Var.n(objH);
                } catch (IOException e) {
                    if (Log.isLoggable("AssetPathFetcher", 3)) {
                        Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
                    }
                    m78Var.f(e);
                }
                break;
            default:
                try {
                    Object objI = i((Uri) comparable, (ContentResolver) obj);
                    this.c = objI;
                    m78Var.n(objI);
                } catch (FileNotFoundException e2) {
                    if (Log.isLoggable("LocalUriFetcher", 3)) {
                        Log.d("LocalUriFetcher", "Failed to open Uri", e2);
                    }
                    m78Var.f(e2);
                    return;
                }
                break;
        }
    }

    public void g(Object obj) throws IOException {
        ((InputStream) obj).close();
    }

    public abstract Object h(AssetManager assetManager, String str);

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    public Object i(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        Uri uriLookupContact;
        InputStream inputStreamOpenContactPhotoInputStream;
        int iMatch = dcx.f.match(uri);
        if (iMatch == 1) {
            uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
            if (uriLookupContact != null) {
                throw new FileNotFoundException("Contact cannot be found");
            }
            inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uriLookupContact, true);
        } else if (iMatch == 3) {
            inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
        } else if (iMatch != 5) {
            inputStreamOpenContactPhotoInputStream = contentResolver.openInputStream(uri);
        } else {
            uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
            if (uriLookupContact != null) {
                throw new FileNotFoundException("Contact cannot be found");
            }
            inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uriLookupContact, true);
        }
        if (inputStreamOpenContactPhotoInputStream != null) {
            return inputStreamOpenContactPhotoInputStream;
        }
        throw new FileNotFoundException(fbu.h(uri, "InputStream is null for "));
    }

    private final void e() {
    }

    private final void f() {
    }
}
