package com.ankai.cardvr.p024ui;

import com.die2ff.usbcam.R;
import com.die2ff.usbcam.share.ShareFiles;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.util.Log;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.ankai.cardvr.p024ui.fragment.PlaybackFragment;
import com.ankai.coredvr.DvrStatus;
import com.ankai.coredvr.MediaItem;
import com.ankai.dvr.service.ProxyService;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000a.p004b.p006b.p007c.C0010d;
import p000a.p004b.p006b.p007c.EnumC0007a;
import p000a.p004b.p006b.p007c.EnumC0011e;
import p000a.p004b.p006b.p008d.C0015d;
import p000a.p004b.p006b.p008d.C0017f;
import p000a.p004b.p006b.p011f.p012n.AbstractDialogC0090j;
import p000a.p004b.p006b.p011f.p012n.DialogC0092l;
import p000a.p004b.p006b.p011f.p012n.ViewOnClickListenerC0091k;
import p000a.p004b.p017d.InterfaceC0105d;

/* JADX INFO: loaded from: classes.dex */
public class PlaybackActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: f */
    public ImageView f411f;

    /* JADX INFO: renamed from: g */
    public ImageView f412g;

    /* JADX INFO: renamed from: h */
    public ImageView f413h;

    /* JADX INFO: renamed from: i */
    public ImageView f414i;

    /** Fork: sends the selected clips to the system share sheet. */
    public ImageView f501S;

    /**
     * Fork: clips already pulled out of the camera and waiting to be shared. They are staged
     * in the app cache because the camera's storage is not browsable.
     */
    private final java.util.ArrayList<java.io.File> f502T = new java.util.ArrayList<>();

    /** Fork: which action the pending download is for (save locally vs. share). */
    private boolean f503U;

    /** Fork: clips waiting to be pulled out of the camera, one command at a time. */
    private final java.util.ArrayDeque<MediaItem> f504V = new java.util.ArrayDeque<>();

    /* JADX INFO: renamed from: j */
    public ImageView f415j;

    /* JADX INFO: renamed from: k */
    public ImageView f416k;

    /* JADX INFO: renamed from: l */
    public ImageView f417l;

    /* JADX INFO: renamed from: m */
    public ImageView f418m;

    /* JADX INFO: renamed from: n */
    public TextView f419n;

    /* JADX INFO: renamed from: o */
    public FrameLayout f420o;

    /* JADX INFO: renamed from: p */
    public PlaybackFragment f421p;

    /* JADX INFO: renamed from: q */
    public int f422q;

    /* JADX INFO: renamed from: r */
    public EnumC0011e f423r;

    /* JADX INFO: renamed from: t */
    public boolean f425t;

    /* JADX INFO: renamed from: s */
    public HashMap<String, PlaybackFragment> f424s = new HashMap<>();

    /* JADX INFO: renamed from: u */
    public HashSet<Integer> f426u = new HashSet<>();

    /* JADX INFO: renamed from: v */
    public PlaybackFragment.InterfaceC0191c f427v = new C0186a();

    /* JADX INFO: renamed from: w */
    public ViewOnClickListenerC0091k.a f428w = new ViewOnClickListenerC0091k.a() { // from class: a.b.b.f.i
        @Override // p000a.p004b.p006b.p011f.p012n.ViewOnClickListenerC0091k.a
        /* JADX INFO: renamed from: a */
        public final void mo207a(Object obj) {
            PlaybackActivity.this.m506a(obj);
        }
    };

    /* JADX INFO: renamed from: com.ankai.cardvr.ui.PlaybackActivity$a */
    public class C0186a implements PlaybackFragment.InterfaceC0191c {
        public C0186a() {
        }

        @Override // com.ankai.cardvr.p024ui.fragment.PlaybackFragment.InterfaceC0191c
        public PlaybackActivity m509a() {
            return PlaybackActivity.this;
        }
    }

    /* JADX INFO: renamed from: com.ankai.cardvr.ui.PlaybackActivity$b */
    public class AsyncTaskC0187b extends AsyncTask<Void, Integer, Void> {

        /* JADX INFO: renamed from: a */
        public boolean f430a = true;

        /* JADX INFO: renamed from: b */
        public EnumC0007a f431b;

        /* JADX INFO: renamed from: c */
        public List<Integer> f432c;

        /* JADX INFO: renamed from: d */
        public List<MediaItem> f433d;

        /* JADX INFO: renamed from: e */
        public List<MediaItem> f434e;

        /* JADX INFO: renamed from: f */
        public List<MediaItem> f435f;

        /* JADX INFO: renamed from: g */
        public List<MediaItem> f436g;

        public AsyncTaskC0187b(EnumC0007a enumC0007a) {
            this.f431b = enumC0007a;
        }

        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m508a() {
            this.f430a = false;
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(Void[] voidArr) {
            this.f432c = new ArrayList();
            this.f432c.addAll(PlaybackActivity.this.f421p.m530g());
            this.f433d = new ArrayList();
            this.f433d.addAll(PlaybackActivity.this.f421p.m524b());
            this.f434e = C0015d.m122b().m129b(PlaybackActivity.this.f421p.m527d(), PlaybackActivity.this.f421p.m532i());
            EnumC0007a enumC0007a = this.f431b;
            if (enumC0007a == EnumC0007a.LOCK) {
                PlaybackFragment playbackFragment = (PlaybackFragment) PlaybackActivity.this.f424s.get(C0015d.m122b().m124a(PlaybackActivity.this.f421p.m527d(), EnumC0011e.LOCK));
                if (playbackFragment != null) {
                    this.f436g = playbackFragment.m524b();
                }
                this.f435f = C0015d.m122b().m129b(PlaybackActivity.this.f421p.m527d(), EnumC0011e.LOCK);
            } else if (enumC0007a == EnumC0007a.UNLOCK) {
                PlaybackFragment playbackFragment2 = (PlaybackFragment) PlaybackActivity.this.f424s.get(C0015d.m122b().m124a(PlaybackActivity.this.f421p.m527d(), EnumC0011e.UNLOCK));
                if (playbackFragment2 != null) {
                    this.f436g = playbackFragment2.m524b();
                }
                this.f435f = C0015d.m122b().m129b(PlaybackActivity.this.f421p.m527d(), EnumC0011e.UNLOCK);
            }
            int size = this.f432c.size();
            int i = 0;
            if (!this.f432c.isEmpty()) {
                int i2 = 0;
                for (int size2 = this.f433d.size() - 1; size2 >= 0 && PlaybackActivity.this.m471l() && this.f430a; size2--) {
                    MediaItem mediaItem = this.f433d.get(size2);
                    Integer numValueOf = Integer.valueOf(mediaItem.m645b());
                    if (this.f432c.contains(numValueOf)) {
                        this.f432c.remove(numValueOf);
                        this.f433d.remove(mediaItem);
                        List<MediaItem> list = this.f434e;
                        if (list != null) {
                            list.remove(mediaItem);
                        }
                        publishProgress(Integer.valueOf(size2));
                        int iOrdinal = this.f431b.ordinal();
                        if (iOrdinal == 0) {
                            ProxyService.m695c().mo57d(mediaItem);
                            C0015d.m122b().m128a(this.f435f, mediaItem);
                            C0015d.m122b().m128a(this.f436g, mediaItem);
                        } else if (iOrdinal == 1) {
                            ProxyService.m695c().mo39a(mediaItem);
                            C0015d.m122b().m128a(this.f435f, mediaItem);
                            C0015d.m122b().m128a(this.f436g, mediaItem);
                        } else if (iOrdinal == 2) {
                            ProxyService.m695c().mo48b(mediaItem);
                        }
                        if (!PlaybackActivity.this.m471l() || !this.f430a) {
                            break;
                        }
                        int i3 = i2 + 1;
                        if (i2 % 10 == 0) {
                            try {
                                Thread.sleep(400L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        } else {
                            try {
                                Thread.sleep(200L);
                            } catch (InterruptedException e2) {
                                e2.printStackTrace();
                            }
                        }
                        i2 = i3;
                    }
                }
                i = i2;
            }
            Log.d("app", "Playback->doInBackground[" + i + " / " + size + "]");
            this.f432c.clear();
            this.f433d.clear();
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Void r2) {
            Log.d("app", "Playback->onPostExecute");
            C0017f.m135b().m141a(PlaybackActivity.this);
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            Log.d("app", "Playback->onPreExecute");
            AbstractDialogC0090j abstractDialogC0090jM136a = C0017f.m135b().m136a(PlaybackActivity.this, 0);
            if (abstractDialogC0090jM136a instanceof DialogC0092l) {
                DialogC0092l dialogC0092l = (DialogC0092l) abstractDialogC0090jM136a;
                final DialogC0092l.a aVar = new DialogC0092l.a() { // from class: a.b.b.f.h
                    @Override // p000a.p004b.p006b.p011f.p012n.DialogC0092l.a
                    /* JADX INFO: renamed from: a */
                    public final void mo208a() {
                        AsyncTaskC0187b.this.m508a();
                    }
                };
                if (aVar != null) {
                    dialogC0092l.f228f.setVisibility(0);
                    dialogC0092l.f228f.setOnClickListener(new View.OnClickListener() { // from class: a.b.b.f.n.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            aVar.mo208a();
                        }
                    });
                } else {
                    dialogC0092l.f228f.setVisibility(8);
                    dialogC0092l.f228f.setOnClickListener(null);
                }
            }
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(Integer[] numArr) {
            String str;
            int iIntValue = numArr[0].intValue();
            if (iIntValue < PlaybackActivity.this.f421p.m524b().size()) {
                MediaItem mediaItem = PlaybackActivity.this.f421p.m524b().get(iIntValue);
                Integer numValueOf = Integer.valueOf(mediaItem.m645b());
                if (PlaybackActivity.this.f421p.m530g().contains(numValueOf)) {
                    PlaybackActivity.this.f421p.m530g().remove(numValueOf);
                    PlaybackActivity.this.f421p.m524b().remove(mediaItem);
                    int iOrdinal = this.f431b.ordinal();
                    if (iOrdinal == 0) {
                        str = PlaybackActivity.this.getString(R.string.title_unlock) + " '" + mediaItem.m648c() + "' ";
                    } else if (iOrdinal == 1) {
                        str = PlaybackActivity.this.getString(R.string.title_lock) + " '" + mediaItem.m653g() + "' ";
                    } else if (iOrdinal != 2) {
                        str = "";
                    } else {
                        str = PlaybackActivity.this.getString(R.string.title_delete) + " '" + mediaItem.m650d() + "' ";
                    }
                    C0017f.m135b().m145c(PlaybackActivity.this, str);
                    PlaybackActivity.this.f421p.m520a();
                    PlaybackActivity playbackActivity = PlaybackActivity.this;
                    playbackActivity.f421p.m527d();
                    playbackActivity.m504a(PlaybackActivity.this.f421p.m532i(), PlaybackActivity.this.f421p.m526c());
                }
            }
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity
    /* JADX INFO: renamed from: b */
    public void mo469b(String str) {
        finish();
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: c */
    public void mo181c(InterfaceC0105d interfaceC0105d, int i) {
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: c */
    public void mo182c(InterfaceC0105d interfaceC0105d, int i, int i2) {
        if (m471l()) {
            C0017f.m135b().m142a(this, i, i2, false);
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: e */
    public void mo188e(InterfaceC0105d interfaceC0105d) {
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: e */
    public void mo190e(InterfaceC0105d interfaceC0105d, String str) {
        if (!this.f504V.isEmpty()) {
            // Skip the failed clip and keep going with the rest of the selection.
            m511c();
            return;
        }
        this.f503U = false;
        if (m471l()) {
            C0017f.m135b().m140a(this, " '" + str.substring(str.lastIndexOf("/") + 1) + "' " + getString(R.string.download_error), 2000);
        }
        C0017f.m135b().m144b(this);
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: h */
    public void mo196h(InterfaceC0105d interfaceC0105d, String str) {
        if (m471l()) {
            C0017f.m135b().m143b(this, str.substring(str.lastIndexOf("/") + 1));
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity
    /* JADX INFO: renamed from: k */
    public void mo470k() {
        setContentView(R.layout.activity_playback);
        findViewById(R.id.back_iv).setOnClickListener(this);
        this.f411f = (ImageView) findViewById(R.id.lock_iv);
        this.f411f.setOnClickListener(this);
        this.f412g = (ImageView) findViewById(R.id.unlock_iv);
        this.f412g.setOnClickListener(this);
        this.f413h = (ImageView) findViewById(R.id.delete_iv);
        this.f413h.setOnClickListener(this);
        this.f414i = (ImageView) findViewById(R.id.download_iv);
        this.f414i.setOnClickListener(this);
        this.f414i.setVisibility(8);
        this.f501S = (ImageView) findViewById(R.id.share_iv);
        this.f501S.setOnClickListener(this);
        this.f501S.setVisibility(8);
        this.f415j = (ImageView) findViewById(R.id.change_position_iv);
        this.f415j.setOnClickListener(this);
        this.f416k = (ImageView) findViewById(R.id.unlock_tab);
        this.f416k.setOnClickListener(this);
        this.f417l = (ImageView) findViewById(R.id.image_tab);
        this.f417l.setOnClickListener(this);
        this.f418m = (ImageView) findViewById(R.id.lock_tab);
        this.f418m.setOnClickListener(this);
        this.f419n = (TextView) findViewById(R.id.title_tv);
        this.f420o = (FrameLayout) findViewById(R.id.main_fragment);
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity
    /* JADX INFO: renamed from: m */
    public void mo472m() {
        C0015d.m122b().m125a();
        if (!ProxyService.m695c().mo249c()) {
            C0017f.m135b().m139a(this, R.string.dvr_device_disconnected, 2000);
            finish();
            return;
        }
        DvrStatus dvrStatusMo85y = ProxyService.m695c().mo85y();
        if (dvrStatusMo85y == null) {
            C0017f.m135b().m139a(this, R.string.dvr_device_disconnected, 2000);
            finish();
            return;
        }
        this.f425t = dvrStatusMo85y.m627e();
        this.f415j.setVisibility(this.f425t ? 0 : 8);
        if (dvrStatusMo85y.m639k()) {
            m500a(this.f425t ? getIntent().getIntExtra("position", 0) : 0);
        } else {
            C0017f.m135b().m139a(this, R.string.tf_card_removed, 2000);
            finish();
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity
    /* JADX INFO: renamed from: n */
    public void mo473n() {
        this.f504V.clear();
        this.f502T.clear();
        this.f503U = false;
        ProxyService.m695c().mo30A();
        Iterator<Map.Entry<String, List<MediaItem>>> it = C0015d.m122b().f88a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().clear();
        }
        C0015d.m122b().m125a();
        this.f424s.clear();
        this.f426u.clear();
        C0017f.m135b().m141a(this);
        C0017f.m135b().m144b(this);
    }

    /* JADX INFO: renamed from: o */
    public final void m507o() {
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        PlaybackFragment playbackFragment = this.f421p;
        if (playbackFragment != null && playbackFragment.m534k()) {
            this.f421p.m533j();
        } else {
            ProxyService.m695c().mo30A();
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.back_iv /* 2131034121 */:
                PlaybackFragment playbackFragment = this.f421p;
                if (playbackFragment != null && playbackFragment.m534k()) {
                    this.f421p.m533j();
                } else {
                    ProxyService.m695c().mo30A();
                    finish();
                }
                break;
            case R.id.change_position_iv /* 2131034131 */:
                if (this.f422q != 0) {
                    m500a(0);
                } else {
                    m500a(1);
                }
                break;
            case R.id.delete_iv /* 2131034136 */:
                m502a(EnumC0007a.DELETE);
                break;
            case R.id.download_iv /* 2131034137 */:
                // Fork: save the selection to /sdcard/MyDvr/download (visible to file managers).
                this.f503U = false;
                if (m512a()) {
                    m502a(EnumC0007a.DOWNLOAD);
                }
                break;
            case R.id.share_iv /* fork */:
                // Fork: pull the clip into the cache and open the share sheet.
                this.f503U = true;
                if (m512a()) {
                    m502a(EnumC0007a.DOWNLOAD);
                }
                break;
            case R.id.image_tab /* 2131034151 */:
                m501a(this.f422q, EnumC0011e.IMAGE);
                break;
            case R.id.lock_iv /* 2131034180 */:
                m502a(EnumC0007a.LOCK);
                break;
            case R.id.lock_tab /* 2131034181 */:
                m501a(this.f422q, EnumC0011e.LOCK);
                break;
            case R.id.unlock_iv /* 2131034271 */:
                m502a(EnumC0007a.UNLOCK);
                break;
            case R.id.unlock_tab /* 2131034272 */:
                m501a(this.f422q, EnumC0011e.UNLOCK);
                break;
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        m501a(this.f422q, this.f423r);
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: b */
    public void mo175b(InterfaceC0105d interfaceC0105d, int i) {
        C0017f.m135b().m138a();
        if (!this.f425t) {
            C0017f.m135b().m136a(this, R.string.load_playback_prepared);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getString(R.string.load_playback_prepared));
        sb.append(" (");
        sb.append(getString(this.f422q == 0 ? R.string.position_front : R.string.position_rear));
        sb.append(") ");
        C0017f.m135b().m137a(this, sb.toString());
    }

    /* JADX INFO: renamed from: a */
    public final void m500a(int i) {
        if (!this.f426u.contains(Integer.valueOf(i))) {
            this.f422q = i;
            this.f426u.add(Integer.valueOf(this.f422q));
            ProxyService.m695c().mo64g(this.f422q);
            return;
        }
        m501a(i, EnumC0011e.UNLOCK);
    }

    /* JADX INFO: renamed from: a */
    public final void m501a(int i, EnumC0011e enumC0011e) {
        Resources resources;
        int i2;
        String strM124a = C0015d.m122b().m124a(i, enumC0011e);
        PlaybackFragment playbackFragment = this.f424s.get(strM124a);
        if (playbackFragment == null) {
            playbackFragment = new PlaybackFragment();
            playbackFragment.m521a(i, enumC0011e, C0015d.m122b().m129b(i, enumC0011e));
            playbackFragment.m522a(this.f427v);
            this.f424s.put(strM124a, playbackFragment);
        } else {
            C0015d c0015dM122b = C0015d.m122b();
            Boolean boolRemove = c0015dM122b.f89b.remove(c0015dM122b.m124a(i, enumC0011e));
            if (boolRemove != null && boolRemove.booleanValue()) {
                playbackFragment.m525b(i, enumC0011e, C0015d.m122b().m129b(i, enumC0011e));
                m503a(enumC0011e);
                m504a(enumC0011e, playbackFragment.m526c());
                m505a(enumC0011e, false);
            }
        }
        if (playbackFragment != this.f421p) {
            getFragmentManager().beginTransaction().replace(R.id.main_fragment, playbackFragment).commit();
            this.f421p = playbackFragment;
            this.f422q = i;
            this.f423r = enumC0011e;
            this.f420o.clearAnimation();
            this.f420o.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fragment_replace));
            m503a(enumC0011e);
            m504a(enumC0011e, playbackFragment.m526c());
            m505a(enumC0011e, false);
            TextView textView = this.f419n;
            if (i == 0) {
                resources = getResources();
                i2 = R.color.forward_txt;
            } else {
                resources = getResources();
                i2 = R.color.backward_txt;
            }
            textView.setTextColor(resources.getColor(i2));
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: k */
    public void mo202k(InterfaceC0105d interfaceC0105d, String str) {
        C0017f.m135b().m144b(this);
        if (!this.f504V.isEmpty()) {
            // More clips from the same selection are still pending.
            m511c();
            return;
        }
        if (this.f503U) {
            // The clip is now in the app cache; hand it to the system share sheet.
            this.f503U = false;
            java.util.List<java.io.File> files = new java.util.ArrayList<>();
            for (java.io.File file : this.f502T) {
                if (file.exists() && file.length() > 0) {
                    files.add(file);
                }
            }
            if (files.isEmpty() && str != null) {
                java.io.File reported = new java.io.File(str);
                if (reported.exists()) {
                    files.add(reported);
                }
            }
            if (files.isEmpty()) {
                C0017f.m135b().m139a(this, R.string.share_failed, 2000);
                return;
            }
            try {
                ShareFiles.share(this, files, getString(R.string.share_chooser));
            } catch (Exception e) {
                com.die2ff.usbcam.log.AppLog.e("Playback", "could not share the clip", e);
                C0017f.m135b().m139a(this, R.string.share_failed, 2000);
            }
            return;
        }
        if (m471l()) {
            C0017f.m135b().m140a(this, " '" + str.substring(str.lastIndexOf("/") + 1) + "' " + getString(R.string.download_completion), 2000);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m503a(EnumC0011e enumC0011e) {
        ImageView imageView = this.f416k;
        EnumC0011e enumC0011e2 = EnumC0011e.UNLOCK;
        int i = R.drawable.event_bg;
        imageView.setBackgroundResource(enumC0011e == enumC0011e2 ? R.drawable.event_bg : android.R.color.transparent);
        this.f418m.setBackgroundResource(enumC0011e == EnumC0011e.LOCK ? R.drawable.event_bg : android.R.color.transparent);
        ImageView imageView2 = this.f417l;
        if (enumC0011e != EnumC0011e.IMAGE) {
            i = android.R.color.transparent;
        }
        imageView2.setBackgroundResource(i);
    }

    /* JADX INFO: renamed from: a */
    public final void m504a(EnumC0011e enumC0011e, int i) {
        String str;
        int iOrdinal = enumC0011e.ordinal();
        if (iOrdinal == 0) {
            str = getString(R.string.unlock_title) + " (" + i + ") ";
        } else if (iOrdinal == 1) {
            str = getString(R.string.lock_title) + " (" + i + ") ";
        } else if (iOrdinal != 2) {
            str = "";
        } else {
            str = getString(R.string.image_title) + " (" + i + ") ";
        }
        if (this.f425t) {
            StringBuilder sb = new StringBuilder();
            sb.append(getString(this.f422q == 0 ? R.string.position_front : R.string.position_rear));
            sb.append(str);
            this.f419n.setText(sb.toString());
            return;
        }
        this.f419n.setText(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m505a(EnumC0011e enumC0011e, boolean z) {
        if (z) {
            int iOrdinal = enumC0011e.ordinal();
            if (iOrdinal == 0) {
                this.f411f.setVisibility(0);
                this.f412g.setVisibility(8);
            } else if (iOrdinal == 1) {
                this.f411f.setVisibility(8);
                this.f412g.setVisibility(0);
            } else if (iOrdinal == 2) {
                this.f411f.setVisibility(8);
                this.f412g.setVisibility(8);
            }
            this.f413h.setVisibility(0);
            // Fork: extracting a locked clip is the whole point of this screen.
            this.f414i.setVisibility(0);
            this.f501S.setVisibility(0);
            return;
        }
        this.f411f.setVisibility(8);
        this.f412g.setVisibility(8);
        this.f413h.setVisibility(8);
        this.f414i.setVisibility(8);
        this.f501S.setVisibility(8);
    }

    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m506a(Object obj) {
        if (obj == EnumC0007a.DOWNLOAD) {
            java.util.List<MediaItem> selected = m510b();
            if (selected.isEmpty()) {
                return;
            }
            this.f502T.clear();
            this.f504V.clear();
            this.f504V.addAll(selected);
            if (this.f503U) {
                // Share: pull every selected clip into the app cache, where the FileProvider
                // can serve it to the share sheet.
                ShareFiles.clearStaged(this);
            }
            m511c();
            return;
        }
        new AsyncTaskC0187b((EnumC0007a) obj).execute(new Void[0]);
    }

    /** Fork: code used when asking for WRITE_EXTERNAL_STORAGE before extracting a clip. */
    private static final int REQUEST_STORAGE = 0x5bca;

    /** Fork: true when the app may write to the shared storage the camera folder lives in. */
    private boolean m512a() {
        if (android.os.Build.VERSION.SDK_INT < android.os.Build.VERSION_CODES.M) {
            return true;
        }
        String permission = android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
        if (checkSelfPermission(permission) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
            return true;
        }
        requestPermissions(new String[]{permission}, REQUEST_STORAGE);
        return false;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(requestCode, permissions, results);
        if (requestCode != REQUEST_STORAGE) {
            return;
        }
        boolean granted = results.length > 0
                && results[0] == android.content.pm.PackageManager.PERMISSION_GRANTED;
        if (granted) {
            m502a(EnumC0007a.DOWNLOAD);
            return;
        }
        C0017f.m135b().m139a(this, R.string.share_permission_needed, 2000);
        this.f503U = false;
    }

    /** Fork: every clip currently ticked in the list, in the order the adapter shows them. */
    private java.util.List<MediaItem> m510b() {
        java.util.List<MediaItem> selected = new java.util.ArrayList<>();
        PlaybackFragment fragment = this.f421p;
        if (fragment == null) {
            return selected;
        }
        java.util.List<Integer> indexes = fragment.m530g();
        for (MediaItem item : fragment.m524b()) {
            if (indexes.contains(Integer.valueOf(item.m645b()))) {
                selected.add(item);
            }
        }
        return selected;
    }

    /** Fork: asks the camera for the next queued clip (the protocol handles one at a time). */
    private void m511c() {
        MediaItem next = this.f504V.poll();
        if (next == null) {
            return;
        }
        File target;
        if (this.f503U) {
            target = new File(ShareFiles.shareDir(this), next.m650d());
            this.f502T.add(target);
        } else {
            // Save: the vendor's own folder, which Android file managers can browse.
            target = new File(C0010d.m99a(C0010d.m112c(), "download"), next.m650d());
        }
        C0017f.m135b().m143b(this, next.m650d());
        ProxyService.m695c().mo40a(next, target.getAbsolutePath());
    }

    /* JADX INFO: renamed from: a */
    public final void m502a(EnumC0007a enumC0007a) {
        PlaybackFragment playbackFragment = this.f421p;
        if (playbackFragment == null || playbackFragment.m531h() <= 0) {
            return;
        }
        MediaItem mediaItem = this.f421p.m528e();
        String title;
        int msgId;
        int ordinal = enumC0007a.ordinal();
        if (ordinal == 0) {
            title = getString(R.string.title_unlock);
            msgId = R.string.msg_unlock;
        } else if (ordinal == 1) {
            title = getString(R.string.title_lock);
            msgId = R.string.msg_lock;
        } else if (ordinal == 2) {
            title = getString(R.string.title_delete);
            msgId = R.string.msg_delete;
        } else if (ordinal == 3) {
            title = getString(R.string.title_download);
            msgId = R.string.msg_download;
        } else {
            return;
        }
        String message = mediaItem == null ? getString(msgId) : title + " '" + mediaItem.m650d() + "' ?";
        ViewOnClickListenerC0091k dialog = new ViewOnClickListenerC0091k(this, 0.4f, 0.0f, title, message, 0);
        dialog.f224k = this.f428w;
        dialog.f223j = enumC0007a;
        dialog.show();
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo160a(InterfaceC0105d interfaceC0105d) {
        C0017f.m135b().m139a(this, R.string.dvr_device_disconnected, 2000);
        finish();
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo171a(InterfaceC0105d interfaceC0105d, DvrStatus dvrStatus) {
        if (dvrStatus.m639k()) {
            return;
        }
        C0017f.m135b().m139a(this, R.string.tf_card_removed, 2000);
        finish();
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo166a(InterfaceC0105d interfaceC0105d, int i, List<MediaItem> list) {
        C0017f.m135b().m141a(this);
        C0015d.m122b().m126a(i);
        C0015d.m122b().m127a(i, list);
        m501a(i, EnumC0011e.UNLOCK);
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo162a(InterfaceC0105d interfaceC0105d, int i) {
        C0017f.m135b().m139a(this, R.string.load_playback_error, 2000);
    }
}
