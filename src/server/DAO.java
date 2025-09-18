package server;

public interface DAO<K, V> {
  int GET = 1;
  int ADD = 2;
  int DELETE = 3;
  int UPDATE = 4;

  V get(K key);
  void add(K key, V value);
  void delete(K key);
  void update(K key, V value);
}
