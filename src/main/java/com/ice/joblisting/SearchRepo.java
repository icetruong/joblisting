package com.ice.joblisting;

import java.util.List;

public interface SearchRepo {
    public List<Post> search(String text);
}
