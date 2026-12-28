package p000a.p004b.p006b.p011f.p012n;

import com.die2ff.usbcam.R;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ankai.cardvr.service.MainService;
import com.ankai.dvr.service.ProxyService;
import com.ankai.libs.Security;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.ZipFile;
import p000a.p001a.p002a.p003a.C0000a;
import p000a.p004b.p005a.AbstractHandlerC0001a;
import p000a.p004b.p005a.HandlerC0003c;
import p000a.p004b.p005a.HandlerC0004d;
import p000a.p004b.p006b.p007c.C0009c;
import p000a.p004b.p006b.p007c.C0010d;
import p000a.p004b.p017d.p018g.C0131l0;
import p000a.p004b.p019e.p020a.C0147a;
import p000a.p004b.p023f.C0161c;

/* JADX INFO: renamed from: a.b.b.f.n.h */
/* JADX INFO: compiled from: AbcDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class DialogC0088h extends AbstractDialogC0090j {

    /* JADX INFO: renamed from: d */
    @SuppressLint({"SimpleDateFormat"})
    public static SimpleDateFormat f207d = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: c */
    public int f208c;

    public DialogC0088h(Context context, float f, float f2, int i) {
        super(context, f, f2);
        this.f208c = i;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x0278  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r5v31, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v35, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v40, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r6v53, types: [java.util.zip.ZipFile] */
    @Override // p000a.p004b.p006b.p011f.p012n.AbstractDialogC0090j
    /* JADX INFO: renamed from: a */
    public void mo215a() {
        boolean z;
        String str;
        setContentView(R.layout.dialog_abc);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int i = this.f208c;
        int i2 = 0;
        if (i != 0) {
            if (i != 1) {
                return;
            }
            m216a(linearLayout, layoutParams, "MD5", "80:6E:E5:C9:85:FE:D5:79:E4:36:88:2B:C3:30:C1:FD");
            m216a(linearLayout, layoutParams, "sMD5", MainService.f330y);
            m216a(linearLayout, layoutParams, "sCrack", Boolean.valueOf(MainService.f329x));
            m216a(linearLayout, layoutParams, "W * H", ProxyService.m695c().mo83w() + " * " + ProxyService.m695c().mo86z());
            m216a(linearLayout, layoutParams, "FirmwareVersion", ProxyService.m695c().mo61f());
            m216a(linearLayout, layoutParams, "FirmwareEdition", ProxyService.m695c().mo78q());
            int iMyPid = Process.myPid();
            LinearLayout.LayoutParams layoutParams2 = layoutParams;
            m217a(linearLayout, layoutParams2, Integer.valueOf(iMyPid), C0161c.m311a(iMyPid), "Kill My", new View.OnClickListener() { // from class: a.b.b.f.n.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0131l0.m281a(new Runnable() { // from class: a.b.b.f.n.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            Process.killProcess(Process.myPid());
                        }
                    }, 500L);
                }
            });
            LinearLayout.LayoutParams layoutParams3 = layoutParams2;
            if (ProxyService.m695c() instanceof HandlerC0004d) {
                LinearLayout.LayoutParams layoutParams4 = layoutParams;
                m217a(linearLayout, layoutParams4, Integer.valueOf(((AbstractHandlerC0001a) ProxyService.m695c()).m5F()), ((AbstractHandlerC0001a) ProxyService.m695c()).m6G(), "Kill MyDvr", new View.OnClickListener() { // from class: a.b.b.f.n.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ((AbstractHandlerC0001a) ProxyService.m695c()).m19e("kill_process");
                    }
                });
                layoutParams3 = layoutParams4;
            }
            LinearLayout.LayoutParams layoutParams5 = layoutParams3;
            if (ProxyService.m694b() instanceof HandlerC0003c) {
                LinearLayout.LayoutParams layoutParams6 = layoutParams;
                m217a(linearLayout, layoutParams6, Integer.valueOf(((AbstractHandlerC0001a) ProxyService.m694b()).m5F()), ((AbstractHandlerC0001a) ProxyService.m694b()).m6G(), "Kill MyAdas", new View.OnClickListener() { // from class: a.b.b.f.n.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ((AbstractHandlerC0001a) ProxyService.m694b()).m19e("kill_process");
                    }
                });
                layoutParams5 = layoutParams6;
            }
            HashMap<String, UsbDevice> deviceList = ((UsbManager) getContext().getSystemService("usb")).getDeviceList();
            if (deviceList != null) {
                for (Map.Entry<String, UsbDevice> entry : deviceList.entrySet()) {
                    StringBuilder sbM0a = C0000a.m0a("");
                    sbM0a.append(i2);
                    m216a(linearLayout, layoutParams, sbM0a.toString(), entry.getValue().toString());
                    i2++;
                }
            }
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) getContext().getSystemService("phone");
            if (telephonyManager != null) {
                m216a(linearLayout, layoutParams, "SimSerialNumber", telephonyManager.getSimSerialNumber());
                m216a(linearLayout, layoutParams, "DeviceId", telephonyManager.getDeviceId());
            }
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        m216a(linearLayout, layoutParams, "MainService", Boolean.valueOf(ProxyService.f665g));
        m216a(linearLayout, layoutParams, "ScreenWidth", Integer.valueOf(C0009c.m95a().f76b));
        m216a(linearLayout, layoutParams, "ScreenHeight", Integer.valueOf(C0009c.m95a().f77c));
        Context context2 = getContext();
        String packageName = getContext().getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            z = false;
        } else {
            try {
                ApplicationInfo applicationInfo = context2.getPackageManager().getApplicationInfo(packageName, 0);
                if (applicationInfo == null || (applicationInfo.flags & 1) == 0) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (PackageManager.NameNotFoundException e7) {
                e7.printStackTrace();
                z = false;
            }
        }
        m216a(linearLayout, layoutParams, "isAppSystem", Boolean.valueOf(z));
        String strM103a = C0010d.m103a("idvr");
        StringBuilder sbM0a2 = C0000a.m0a("sys32: ");
        sbM0a2.append(C0010d.m110b("idvr"));
        sbM0a2.append(", sys64: ");
        sbM0a2.append(C0010d.m114c("idvr"));
        m216a(linearLayout, layoutParams, strM103a, sbM0a2.toString());
        String strM103a2 = C0010d.m103a("security");
        StringBuilder sbM0a3 = C0000a.m0a("sys32: ");
        sbM0a3.append(C0010d.m110b("security"));
        sbM0a3.append(", sys64: ");
        sbM0a3.append(C0010d.m114c("security"));
        m216a(linearLayout, layoutParams, strM103a2, sbM0a3.toString());
        String strM103a3 = C0010d.m103a("bs");
        StringBuilder sbM0a4 = C0000a.m0a("sys32: ");
        sbM0a4.append(C0010d.m110b("bs"));
        sbM0a4.append(", sys64: ");
        sbM0a4.append(C0010d.m114c("bs"));
        m216a(linearLayout, layoutParams, strM103a3, sbM0a4.toString());
        m216a(linearLayout, layoutParams, "", "");
        String packageCodePath = getContext().getPackageCodePath();
        m216a(linearLayout, layoutParams, "APK", packageCodePath + " (" + C0010d.m100a(new File(packageCodePath).length()) + ") ");
        m216a(linearLayout, layoutParams, "READY", (Boolean) C0147a.m296a().m297a(C0147a.a.READY));
        m216a(linearLayout, layoutParams, "USER", (String) C0010d.m108b(getContext(), "USER"));
        m216a(linearLayout, layoutParams, "SOURCE", (Integer) C0010d.m108b(getContext(), "SOURCE"));
        m216a(linearLayout, layoutParams, "HASH", (String) C0010d.m108b(getContext(), "HASH"));
        m216a(linearLayout, layoutParams, "DATE", (String) C0010d.m108b(getContext(), "DATE"));
        m216a(linearLayout, layoutParams, "", "");
        m216a(linearLayout, layoutParams, "IS_REPLACE", true);
        m216a(linearLayout, layoutParams, "REPLACE", C0010d.m101a(getContext(), "dvr.json", "UTF-8"));
        m216a(linearLayout, layoutParams, "SUPPORT", "{\"akfile\":0,\"yzfile\":1,\"jrfile\":2}");
        m216a(linearLayout, layoutParams, "MyDvr_Version", "v1.4.0 (Build 470)");
        m216a(linearLayout, layoutParams, "MyDvr_Date", "Mon Oct 26 14:23:48 CST 2020");
        m216a(linearLayout, layoutParams, "MyDvr_Time", 1603693428647L);
        m216a(linearLayout, layoutParams, "MyDvr_Hash", "22aa5b56a0eecd984609611d34d0f07726595b0c");
        m216a(linearLayout, layoutParams, "", "");
        if (C0010d.m113c(getContext(), "security")) {
            int iNativeGet = Security.nativeGet();
            if (iNativeGet == -1) {
                // The native check still compares against the vendor certificate, which this
                // fork cannot have, so -1 is the expected answer here. The gate it feeds in
                // MyDvr::connect() is patched out (README, "Signature gate"); this value is
                // only reported for diagnostics.
                str = "Fork (not the vendor key)";
            } else if (iNativeGet != 0) {
                str = iNativeGet != 1 ? "" : "Private";
            } else {
                str = "Public";
            }
        } else {
            str = "false";
        }
        m216a(linearLayout, layoutParams, "SECURITY", str);
        m216a(linearLayout, layoutParams, "BS", Boolean.valueOf(C0010d.m113c(getContext(), "bs")));
        m216a(linearLayout, layoutParams, "", "");
        m216a(linearLayout, layoutParams, "APPLICATION_ID", "com.ankai.cardvr");
        m216a(linearLayout, layoutParams, "VERSION_CODE", 50000);
        m216a(linearLayout, layoutParams, "VERSION_NAME", "v1.0.0");
        m216a(linearLayout, layoutParams, "FLAVOR", "my");
        m216a(linearLayout, layoutParams, "TIME", 1603693426128L);
        m216a(linearLayout, layoutParams, "", "");
        m216a(linearLayout, layoutParams, "IS_EXTENDER", true);
        m216a(linearLayout, layoutParams, "IS_UPGRADE", true);
        m216a(linearLayout, layoutParams, "IS_WINDOW", true);
        m216a(linearLayout, layoutParams, "IS_WINDOW_SHOW", false);
        m216a(linearLayout, layoutParams, "IS_NOTIFICATION", false);
        m216a(linearLayout, layoutParams, "IS_NOTIFICATION_SHOW", false);
        m216a(linearLayout, layoutParams, "IS_SNAPSHOT_SOUND", false);
        m216a(linearLayout, layoutParams, "IS_SELECT_ALL", false);
        m216a(linearLayout, layoutParams, "IS_DOWNLOAD", false);
        m216a(linearLayout, layoutParams, "IS_SEEK", false);
        m216a(linearLayout, layoutParams, "", "");
        Field[] declaredFields = Build.VERSION.class.getDeclaredFields();
        if (declaredFields != null) {
            for (Field field : declaredFields) {
                try {
                    field.setAccessible(true);
                    String name = field.getName();
                    Object obj3 = field.get(null);
                    m216a(linearLayout, layoutParams, name, obj3 != null ? obj3.getClass().isArray() ? Arrays.toString((Object[]) obj3) : obj3.toString() : null);
                } catch (Exception e8) {
                    e8.printStackTrace();
                }
            }
        }
        m216a(linearLayout, layoutParams, "", "");
        Field[] declaredFields2 = Build.class.getDeclaredFields();
        if (declaredFields2 != null) {
            int length = declaredFields2.length;
            while (i2 < length) {
                Field field2 = declaredFields2[i2];
                try {
                    field2.setAccessible(true);
                    String name2 = field2.getName();
                    Object obj4 = field2.get(null);
                    m216a(linearLayout, layoutParams, name2, obj4 != null ? obj4.getClass().isArray() ? Arrays.toString((Object[]) obj4) : obj4.toString() : null);
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
                i2++;
            }
        }
        m216a(linearLayout, layoutParams, "", "");
    }

    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: a */
    public final void m216a(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, Object obj, Object obj2) {
        m217a(viewGroup, layoutParams, obj, obj2, null, null);
    }

    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: a */
    public final void m217a(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, Object obj, Object obj2, String str, View.OnClickListener onClickListener) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dialog_abc_item, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.key_tv);
        StringBuilder sb = new StringBuilder();
        sb.append(obj == null ? "" : obj.toString());
        sb.append(": ");
        textView.setText(sb.toString());
        ((TextView) viewInflate.findViewById(R.id.value_tv)).setText(obj2 != null ? obj2.toString() : "");
        if (!TextUtils.isEmpty(str)) {
            Button button = (Button) viewInflate.findViewById(R.id.item_btn);
            button.setText(str);
            button.setOnClickListener(onClickListener);
            button.setVisibility(0);
        }
        viewGroup.addView(viewInflate, layoutParams);
    }
}
