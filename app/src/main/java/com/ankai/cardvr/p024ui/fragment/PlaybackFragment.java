package com.ankai.cardvr.p024ui.fragment;

import com.die2ff.usbcam.R;

import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.ankai.cardvr.p024ui.PlaybackActivity;
import com.ankai.cardvr.p024ui.PlayingActivity;
import com.ankai.coredvr.MediaItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p000a.p001a.p002a.p003a.C0000a;
import p000a.p004b.p006b.p007c.EnumC0011e;

/* JADX INFO: loaded from: classes.dex */
public class PlaybackFragment extends Fragment implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener, View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public AbsListView f458a;

    /* JADX INFO: renamed from: b */
    public CheckBox f459b;

    /* JADX INFO: renamed from: c */
    public View f460c;

    /* JADX INFO: renamed from: d */
    public BaseAdapter f461d;

    /* JADX INFO: renamed from: e */
    public ArrayList<MediaItem> f462e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public ArrayList<Integer> f463f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public int f464g;

    /* JADX INFO: renamed from: h */
    public EnumC0011e f465h;

    /* JADX INFO: renamed from: i */
    public InterfaceC0191c f466i;

    /* JADX INFO: renamed from: com.ankai.cardvr.ui.fragment.PlaybackFragment$b */
    public class C0190b extends BaseAdapter {

        /* JADX INFO: renamed from: a */
        public Context f467a;

        /* JADX INFO: renamed from: com.ankai.cardvr.ui.fragment.PlaybackFragment$b$a */
        public final class a {

            /* JADX INFO: renamed from: a */
            public CheckBox f469a;

            /* JADX INFO: renamed from: b */
            public ImageView f470b;

            /* JADX INFO: renamed from: c */
            public TextView f471c;

            /* JADX INFO: renamed from: d */
            public TextView f472d;

            public a() {
            }
        }

        public C0190b(Context context) {
            this.f467a = context;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return PlaybackFragment.this.f462e.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return PlaybackFragment.this.f462e.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            a aVar;
            Resources resources;
            int i2;
            if (view == null) {
                view = LayoutInflater.from(this.f467a).inflate(R.layout.fragment_playback_item, (ViewGroup) null);
                aVar = new a();
                aVar.f469a = (CheckBox) view.findViewById(R.id.item_cb);
                aVar.f470b = (ImageView) view.findViewById(R.id.icon_iv);
                aVar.f471c = (TextView) view.findViewById(R.id.name_tv);
                aVar.f472d = (TextView) view.findViewById(R.id.time_tv);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            MediaItem mediaItem = PlaybackFragment.this.f462e.get(i);
            if (mediaItem.m655i()) {
                aVar.f470b.setImageResource(R.drawable.image_view);
            } else {
                aVar.f470b.setImageResource(mediaItem.m654h() ? R.drawable.video_lock : R.drawable.video_unlock);
            }
            TextView textView = aVar.f471c;
            PlaybackFragment playbackFragment = PlaybackFragment.this;
            if (playbackFragment.f464g == 0) {
                resources = playbackFragment.getResources();
                i2 = R.color.forward_txt;
            } else {
                resources = playbackFragment.getResources();
                i2 = R.color.backward_txt;
            }
            textView.setTextColor(resources.getColor(i2));
            aVar.f471c.setText(mediaItem.m650d());
            TextView textView2 = aVar.f472d;
            String strM641a = mediaItem.m641a();
            textView2.setText(strM641a == null ? "" : strM641a.substring(0, strM641a.lastIndexOf(":")));
            if (PlaybackFragment.this.m534k()) {
                aVar.f469a.setVisibility(0);
                aVar.f469a.setChecked(PlaybackFragment.this.f463f.contains(Integer.valueOf(mediaItem.m645b())));
            } else {
                aVar.f469a.setVisibility(4);
                aVar.f469a.setChecked(false);
            }
            return view;
        }
    }

    /* JADX INFO: renamed from: com.ankai.cardvr.ui.fragment.PlaybackFragment$c */
    public interface InterfaceC0191c {
        /** The activity hosting this fragment, used for the shared playback actions. */
        PlaybackActivity m509a();
    }

    /* JADX INFO: renamed from: a */
    public void m521a(int i, EnumC0011e enumC0011e, List<MediaItem> list) {
        this.f464g = i;
        this.f465h = enumC0011e;
        this.f462e.clear();
        this.f462e.addAll(list);
    }

    /* JADX INFO: renamed from: b */
    public List<MediaItem> m524b() {
        return this.f462e;
    }

    /* JADX INFO: renamed from: c */
    public int m526c() {
        return this.f462e.size();
    }

    /* JADX INFO: renamed from: d */
    public int m527d() {
        return this.f464g;
    }

    /* JADX INFO: renamed from: e */
    public MediaItem m528e() {
        if (this.f463f.size() == 1) {
            int iIntValue = this.f463f.get(0).intValue();
            for (MediaItem mediaItem : this.f462e) {
                if (mediaItem.m645b() == iIntValue) {
                    return mediaItem;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final String m529f() {
        StringBuilder sbM0a = C0000a.m0a("  ( ");
        sbM0a.append(this.f463f.size());
        sbM0a.append("  /  ");
        sbM0a.append(this.f462e.size());
        sbM0a.append(" )  ");
        return sbM0a.toString();
    }

    /* JADX INFO: renamed from: g */
    public List<Integer> m530g() {
        return this.f463f;
    }

    /* JADX INFO: renamed from: h */
    public int m531h() {
        return this.f463f.size();
    }

    /* JADX INFO: renamed from: i */
    public EnumC0011e m532i() {
        return this.f465h;
    }

    /* JADX INFO: renamed from: j */
    public void m533j() {
        if (this.f460c != null) {
            this.f463f.clear();
            this.f460c.setVisibility(4);
            InterfaceC0191c interfaceC0191c = this.f466i;
            if (interfaceC0191c != null) {
                int i = this.f464g;
                this.f466i.m509a().m505a(this.f465h, false);
            }
            this.f459b.setText(m529f());
        }
        BaseAdapter baseAdapter = this.f461d;
        if (baseAdapter != null) {
            baseAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m534k() {
        View view = this.f460c;
        return view != null && view.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: l */
    public void m535l() {
        if (this.f460c != null) {
            this.f463f.clear();
            this.f460c.setVisibility(0);
            InterfaceC0191c interfaceC0191c = this.f466i;
            if (interfaceC0191c != null) {
                int i = this.f464g;
                this.f466i.m509a().m505a(this.f465h, true);
            }
            this.f459b.setText(m529f());
        }
        BaseAdapter baseAdapter = this.f461d;
        if (baseAdapter != null) {
            baseAdapter.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.cb) {
            if (id != R.id.close_iv) {
                return;
            }
            m533j();
            return;
        }
        boolean zIsChecked = this.f459b.isChecked();
        this.f463f.clear();
        if (zIsChecked) {
            Iterator<MediaItem> it = this.f462e.iterator();
            while (it.hasNext()) {
                this.f463f.add(Integer.valueOf(it.next().m645b()));
            }
        }
        this.f459b.setButtonDrawable(zIsChecked ? R.drawable.checkbox_some_selector : R.drawable.checkbox_none_selector);
        this.f459b.setText(m529f());
        this.f461d.notifyDataSetChanged();
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_playback, viewGroup, false);
        this.f460c = viewInflate.findViewById(R.id.btn_view);
        viewInflate.findViewById(R.id.close_iv).setOnClickListener(this);
        this.f459b = (CheckBox) viewInflate.findViewById(R.id.cb);
        this.f459b.setEnabled(false);
        this.f463f.clear();
        this.f461d = new C0190b(getActivity());
        this.f458a = (AbsListView) viewInflate.findViewById(R.id.list_view);
        this.f458a.setOnItemClickListener(this);
        this.f458a.setOnItemLongClickListener(this);
        this.f458a.setAdapter((ListAdapter) this.f461d);
        return viewInflate;
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        MediaItem mediaItem = (MediaItem) adapterView.getAdapter().getItem(i);
        if (m534k()) {
            m523a(mediaItem);
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) PlayingActivity.class);
        intent.putExtra("position", this.f464g);
        intent.putExtra("type", this.f465h.name());
        intent.putExtra("index", mediaItem.m645b());
        startActivity(intent);
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (m534k()) {
            return true;
        }
        m535l();
        m523a((MediaItem) adapterView.getAdapter().getItem(i));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m525b(int i, EnumC0011e enumC0011e, List<MediaItem> list) {
        this.f464g = i;
        this.f465h = enumC0011e;
        this.f462e.clear();
        this.f462e.addAll(list);
        BaseAdapter baseAdapter = this.f461d;
        if (baseAdapter != null) {
            baseAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m522a(InterfaceC0191c interfaceC0191c) {
        this.f466i = interfaceC0191c;
    }

    /* JADX INFO: renamed from: a */
    public void m520a() {
        this.f459b.setText(m529f());
        if (this.f462e.isEmpty() && m534k()) {
            this.f459b.setChecked(false);
            this.f460c.setVisibility(4);
            InterfaceC0191c interfaceC0191c = this.f466i;
            if (interfaceC0191c != null) {
                int i = this.f464g;
                this.f466i.m509a().m505a(this.f465h, false);
            }
        }
        BaseAdapter baseAdapter = this.f461d;
        if (baseAdapter != null) {
            baseAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m523a(MediaItem mediaItem) {
        Integer numValueOf = Integer.valueOf(mediaItem.m645b());
        if (this.f463f.contains(numValueOf)) {
            this.f463f.remove(numValueOf);
        } else {
            this.f463f.add(numValueOf);
        }
        Collections.reverse(this.f463f);
        InterfaceC0191c interfaceC0191c = this.f466i;
        if (interfaceC0191c != null) {
            int i = this.f464g;
            EnumC0011e enumC0011e = this.f465h;
            this.f463f.size();
            this.f466i.m509a().m507o();
        }
        if (this.f463f.isEmpty()) {
            this.f459b.setButtonDrawable(R.drawable.checkbox_none_selector);
            this.f459b.setChecked(false);
        } else {
            this.f459b.setButtonDrawable(R.drawable.checkbox_some_selector);
            this.f459b.setChecked(this.f463f.size() == this.f462e.size());
        }
        this.f459b.setText(m529f());
        this.f461d.notifyDataSetChanged();
        // Fork: the action bar has to reflect the new selection size as items are ticked.
        if (this.f466i != null) {
            this.f466i.m509a().m505a(this.f465h, !this.f463f.isEmpty());
        }
    }
}
