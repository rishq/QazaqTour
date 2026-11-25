package defpackage;

import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.Window;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class z13 extends mk1 implements ejf, ve8, fhe {
    public volatile wh c;
    public final Object d = new Object();
    public boolean e = false;
    public Toolbar f;
    public boolean g;
    public ast h;
    public al5 i;
    public final al5 j;
    public ofy k;
    public ConnectivityManager l;
    public s0o m;
    public qi9 n;
    public qi9 o;
    public final HashMap p;

    public z13() {
        addOnContextAvailableListener(new luf(this, (byte) 0));
        this.j = new al5();
        this.p = new HashMap();
        new AtomicReference(hpr.e);
    }

    public final void A(r96 r96Var) {
        ehn ehnVarW = new vf3(new qoi(this.l, getResources(), (byte) 14), (byte) 2).E(tvu.b).w(tvu.e);
        vnh vnhVar = new vnh(new w13((Object) this, (Object) r96Var, (byte) 0), new pnk("BaseActivity", "Error finding network availability", (byte) 1), cn1.e);
        ehnVarW.b(vnhVar);
        this.j.a(vnhVar);
    }

    public final void B(String str) {
        Toolbar toolbar = this.f;
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            Toolbar toolbar2 = this.f;
            toolbar2.setOutlineProvider(new x13((byte) 0));
            toolbar2.setClipToOutline(false);
            xb supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.v();
                supportActionBar.q(true);
                if (((TextView) this.f.findViewById(R.id.action_bar_title)) != null) {
                    supportActionBar.s(false);
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                setTitle(str);
            }
        }
    }

    @Override // defpackage.ehe
    public final Object C() {
        return s().C();
    }

    public final void D(long j, mb20 mb20Var) {
        gn.k(this, j, this.m, mb20Var);
    }

    public void E(long j, sgm sgmVar) {
        startActivity(us5.d(this, new mcs(j), false, null, null, false, false, false, Boolean.FALSE, null, null));
    }

    public void F(long j, sgm sgmVar) {
        startActivity(us5.d(this, new pcs(j), false, null, null, false, false, false, Boolean.FALSE, null, null));
    }

    public final void G(y60 y60Var) {
        v2y v2yVar = gn.a;
        y60Var.getClass();
        gn.l(this, y60Var, false, false);
    }

    @Override // defpackage.ejf
    public final p61 androidInjector() {
        qi9 qi9Var = this.o;
        return qi9Var != null ? qi9Var : this.n;
    }

    @Override // defpackage.mk1, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(b8j.b(context));
    }

    @Override // androidx.activity.ComponentActivity, defpackage.ijf
    public final il20 getDefaultViewModelProviderFactory() {
        return u84.x(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == 5000) {
            String name = getClass().getName();
            intent.toString();
            y.a(name, "Finishing with navigation needed");
            setResult(i2, intent);
            finish();
            return;
        }
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.p;
        if (!map.containsKey(numValueOf) || i2 != -1) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        try {
            if (((ggz) intent.getSerializableExtra("attribute selection result")) == null) {
                throw new RuntimeException();
            }
            fbu.u(map.get(Integer.valueOf(i)));
            throw null;
        } catch (Exception unused) {
            y.c("BaseActivity", "failed to convert trail attribute picker results into a trail attribute", true);
        }
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public void onCreate(Bundle bundle) {
        qpy l530Var;
        fp1.a().f(mq1.TimeToStartedWarm);
        setTheme(R.style.BaseActivityTheme);
        Window window = getWindow();
        c6j c6jVar = new c6j(getWindow().getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            l530Var = new m530(window, c6jVar);
        } else {
            l530Var = i >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
        }
        l530Var.g(!((getResources().getConfiguration().uiMode & 48) == 32));
        l530Var.f(!((getResources().getConfiguration().uiMode & 48) == 32));
        if (!u()) {
            ut3.w0(this);
            this.o = this.n;
        }
        y(bundle);
        this.g = true;
        setTaskDescription(new ActivityManager.TaskDescription(getString(R.string.app_name), BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher), getResources().getColor(R.color.colorPrimaryDark)));
        y.a("BaseActivity", "onCreate: " + this);
    }

    @Override // defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public void onDestroy() {
        this.j.d();
        z();
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public void onPause() {
        super.onPause();
        al5 al5Var = this.i;
        if (al5Var != null) {
            al5Var.dispose();
            this.i = null;
        }
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        y.g("BaseActivity", "Restoring instance state - Bundle " + bundle.toString());
        try {
            super.onRestoreInstanceState(bundle);
        } catch (Exception e) {
            y.b("BaseActivity", "Error restoring instance state", e);
        }
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public void onResume() {
        fp1.a().c(mq1.TimeToStartedHot);
        fp1.a().c(mq1.TimeToStartedWarm);
        fp1.a().c(mq1.TimeToStartedCold);
        fp1.a().d(m7a.a);
        super.onResume();
        this.g = true;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onSaveInstanceState(bundle, persistableBundle);
        this.g = false;
    }

    @Override // defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public void onStart() {
        fp1.a().f(mq1.TimeToStartedHot);
        super.onStart();
        this.g = true;
    }

    public final wh s() {
        if (this.c == null) {
            synchronized (this.d) {
                try {
                    if (this.c == null) {
                        this.c = new wh(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c;
    }

    @Override // android.app.Activity
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        TextView textView = (TextView) this.f.findViewById(R.id.action_bar_title);
        if (textView != null) {
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        sb1 sb1Var = new sb1(this, intent, (byte) 2);
        StrictMode.allowThreadDiskReads().getClass();
        sb1Var.invoke();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        try {
            super.startActivityForResult(intent, i);
            if (i == 5002) {
                y.a("BaseActivity", "Activity restarted after google api resolution");
            }
        } catch (ActivityNotFoundException e) {
            Toast.makeText(getBaseContext(), R.string.failure_unknown_error, 0).show();
            y.b("BaseActivity", "Error in startActivityForResult, toast shown", e);
        } catch (Exception e2) {
            y.b("BaseActivity", "Error in startActivityForResult", e2);
        }
    }

    public void t() {
        if (this.e) {
            return;
        }
        this.e = true;
        ((lx7) ((h23) C())).d(this);
    }

    public boolean u() {
        return false;
    }

    public final /* synthetic */ Unit v(Intent intent) {
        super.startActivity(intent);
        return Unit.a;
    }

    public void w() {
        y.a(getClass().getName(), String.format("Attempting navigation to destination %d", 3));
        Intent intent = new Intent();
        intent.putExtra("NAVIGATION_DESTINATION", 3);
        setResult(Level.TRACE_INT, intent);
        finish();
    }

    public final void y(Bundle bundle) {
        super.onCreate(bundle);
        s().c();
    }

    public final void z() {
        super.onDestroy();
        s().a();
    }

    @Override // android.app.Activity
    public final void setTitle(int i) {
        super.setTitle(i);
        TextView textView = (TextView) this.f.findViewById(R.id.action_bar_title);
        if (textView != null) {
            textView.setText(i);
            textView.setVisibility(0);
        }
    }
}
