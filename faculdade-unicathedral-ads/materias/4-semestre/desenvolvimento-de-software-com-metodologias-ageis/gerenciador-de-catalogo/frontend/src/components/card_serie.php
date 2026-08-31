<a href="detalhes.php?id=<?php echo htmlspecialchars($serie['idseries']); ?>" style="text-decoration: none; color: inherit;">
    <article class="card">
        <img src="<?php echo htmlspecialchars($serie['url_capa']); ?>" alt="Capa de <?php echo htmlspecialchars($serie['titulo']); ?>">
        <h2><?php echo htmlspecialchars($serie['titulo']); ?></h2>
    </article>
</a>