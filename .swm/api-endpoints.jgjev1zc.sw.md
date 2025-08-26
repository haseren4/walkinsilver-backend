---
title: API Endpoints
---
<SwmSnippet path="/src/main/java/com/example/trial/controllers/GemstoneController.java" line="19" collapsed>

---

&nbsp;

```java
    @GetMapping("api/gem/all")
    public List<Gemstone> getAllGemstone(){return gemstoneService.getAllGemstones();}

    @GetMapping("api/gem/type={type}")
    public List<Gemstone> getGemstonesByType(@PathVariable("type") String type){return gemstoneService.getGemstonesByType(type);}

    @GetMapping("api/gem/{id}")
    public Gemstone getGemstoneById(@PathVariable("id") int id){return gemstoneService.getGemstonebyId(id);}

    @PostMapping("api/gem/add")
    public void addGemstone(@RequestBody Gemstone gemstone){
        System.out.println(gemstone);
        gemstoneService.addGemstone(gemstone);
    }
```

---

</SwmSnippet>

<SwmMeta version="3.0.0" repo-id="Z2l0aHViJTNBJTNBd2Fsa2luc2lsdmVyLWJhY2tlbmQlM0ElM0FoYXNlcmVuNA==" repo-name="walkinsilver-backend"><sup>Powered by [Swimm](https://app.swimm.io/)</sup></SwmMeta>
