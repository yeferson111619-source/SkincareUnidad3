package com.yeferson.crudproductoorm;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
import java.util.Scanner;

public class CRUDProductoORM {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n===== SISTEMA SKINCARE - UNIDAD 3 =====");
            System.out.println("1. Cargar datos iniciales");
            System.out.println("2. Listar productos skincare");
            System.out.println("3. Consulta JPQL 1: productos por tipo de piel y precio");
            System.out.println("4. Consulta JPQL 2: productos por ingrediente activo y stock");
            System.out.println("5. Consulta JPQL 3: reseñas por rutina y calificación");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> cargarDatosIniciales();
                case 2 -> listarProductos();
                case 3 -> consultaProductosPorTipoPielYPrecio();
                case 4 -> consultaProductosPorIngredienteYStock();
                case 5 -> consultaResenasPorRutinaYCalificacion();
                case 6 -> System.out.println("Programa finalizado.");
                default -> System.out.println("Opción incorrecta.");
            }

        } while (opcion != 6);

        HibernateUtil.getSessionFactory().close();
    }

    public static void cargarDatosIniciales() {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        Long cantidadProductos = session
                .createQuery("SELECT COUNT(p) FROM Producto p", Long.class)
                .uniqueResult();

        if (cantidadProductos > 0) {
            System.out.println("Los datos iniciales ya fueron cargados anteriormente.");
            transaction.rollback();
            session.close();
            return;
        }

        TipoPiel grasa = new TipoPiel("Grasa", "Piel con exceso de sebo y brillo facial");
        TipoPiel seca = new TipoPiel("Seca", "Piel con falta de hidratación");
        TipoPiel mixta = new TipoPiel("Mixta", "Piel con zona T grasa y mejillas normales o secas");
        TipoPiel sensible = new TipoPiel("Sensible", "Piel que puede irritarse con facilidad");

        IngredienteActivo vitaminaC = new IngredienteActivo("Vitamina C", "Ayuda a iluminar la piel");
        IngredienteActivo acidoHialuronico = new IngredienteActivo("Ácido hialurónico", "Ayuda a hidratar la piel");
        IngredienteActivo niacinamida = new IngredienteActivo("Niacinamida", "Ayuda a controlar grasa y poros");
        IngredienteActivo aloeVera = new IngredienteActivo("Aloe vera", "Ayuda a calmar e hidratar la piel");

        RutinaCuidado dia = new RutinaCuidado("Rutina de día", "Mañana");
        RutinaCuidado noche = new RutinaCuidado("Rutina de noche", "Noche");
        RutinaCuidado antiacne = new RutinaCuidado("Rutina antiacné", "Día y noche");

        session.persist(grasa);
        session.persist(seca);
        session.persist(mixta);
        session.persist(sensible);

        session.persist(vitaminaC);
        session.persist(acidoHialuronico);
        session.persist(niacinamida);
        session.persist(aloeVera);

        session.persist(dia);
        session.persist(noche);
        session.persist(antiacne);

        Producto p1 = new Producto("Limpiador facial hidratante", "Limpia suavemente sin resecar", 12.50, 30, seca, acidoHialuronico, dia);
        Producto p2 = new Producto("Sérum vitamina C", "Sérum iluminador para uso diario", 18.75, 15, mixta, vitaminaC, dia);
        Producto p3 = new Producto("Protector solar SPF 50", "Protección solar facial de alta cobertura", 20.00, 25, sensible, aloeVera, dia);
        Producto p4 = new Producto("Crema hidratante aloe vera", "Crema calmante e hidratante", 14.80, 18, sensible, aloeVera, noche);
        Producto p5 = new Producto("Mascarilla de arcilla", "Ayuda a controlar el exceso de grasa", 10.00, 12, grasa, niacinamida, antiacne);
        Producto p6 = new Producto("Tónico facial refrescante", "Tonifica y refresca la piel", 9.50, 40, mixta, aloeVera, dia);
        Producto p7 = new Producto("Exfoliante facial suave", "Remueve impurezas de forma delicada", 11.25, 20, grasa, niacinamida, noche);
        Producto p8 = new Producto("Contorno de ojos nutritivo", "Ayuda a hidratar la zona de los ojos", 16.90, 10, seca, acidoHialuronico, noche);
        Producto p9 = new Producto("Gel antiacné", "Ayuda a controlar brotes e imperfecciones", 13.60, 8, grasa, niacinamida, antiacne);
        Producto p10 = new Producto("Agua micelar limpiadora", "Limpia maquillaje e impurezas", 8.75, 35, sensible, aloeVera, noche);

        session.persist(p1);
        session.persist(p2);
        session.persist(p3);
        session.persist(p4);
        session.persist(p5);
        session.persist(p6);
        session.persist(p7);
        session.persist(p8);
        session.persist(p9);
        session.persist(p10);

        session.persist(new ResenaCliente("Ana", "Muy buen producto para mi piel.", 5, p2));
        session.persist(new ResenaCliente("Camila", "Me ayudó bastante con la hidratación.", 4, p4));
        session.persist(new ResenaCliente("Daniela", "Buen producto para rutina antiacné.", 5, p9));
        session.persist(new ResenaCliente("María", "Me gustó para usar en la noche.", 4, p8));
        session.persist(new ResenaCliente("Valeria", "Excelente protector solar.", 5, p3));

        transaction.commit();
        session.close();

        System.out.println("Datos iniciales cargados correctamente.");
    }

    public static void listarProductos() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Producto> productos = session
                .createQuery("FROM Producto p ORDER BY p.id ASC", Producto.class)
                .list();

        System.out.println("\nLISTADO DE PRODUCTOS SKINCARE:");

        for (Producto producto : productos) {
            System.out.println(producto);
        }

        session.close();
    }

    public static void consultaProductosPorTipoPielYPrecio() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.println("\nConsulta natural:");
        System.out.println("Consultar productos recomendados para piel grasa con precio menor o igual a $15, ordenados por precio.");

        List<Producto> productos = session
                .createQuery("""
                        SELECT p FROM Producto p
                        WHERE p.tipoPiel.nombre = :tipoPiel
                        AND p.precio <= :precioMaximo
                        ORDER BY p.precio ASC
                        """, Producto.class)
                .setParameter("tipoPiel", "Grasa")
                .setParameter("precioMaximo", 15.00)
                .setFirstResult(0)
                .setMaxResults(5)
                .list();

        System.out.println("\nRESULTADO CONSULTA JPQL 1:");

        for (Producto producto : productos) {
            System.out.println(producto);
        }

        session.close();
    }

    public static void consultaProductosPorIngredienteYStock() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.println("\nConsulta natural:");
        System.out.println("Consultar productos con Niacinamida que tengan stock disponible, ordenados por mayor stock.");

        List<Producto> productos = session
                .createQuery("""
                        SELECT p FROM Producto p
                        WHERE p.ingredienteActivo.nombre = :ingrediente
                        AND p.stock > :stockMinimo
                        ORDER BY p.stock DESC
                        """, Producto.class)
                .setParameter("ingrediente", "Niacinamida")
                .setParameter("stockMinimo", 0)
                .setFirstResult(0)
                .setMaxResults(5)
                .list();

        System.out.println("\nRESULTADO CONSULTA JPQL 2:");

        for (Producto producto : productos) {
            System.out.println(producto);
        }

        session.close();
    }

    public static void consultaResenasPorRutinaYCalificacion() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.println("\nConsulta natural:");
        System.out.println("Consultar reseñas de productos de rutina de noche con calificación mayor o igual a 4, ordenadas por calificación.");

        List<ResenaCliente> resenas = session
                .createQuery("""
                        SELECT r FROM ResenaCliente r
                        WHERE r.producto.rutinaCuidado.nombre = :rutina
                        AND r.calificacion >= :calificacion
                        ORDER BY r.calificacion DESC
                        """, ResenaCliente.class)
                .setParameter("rutina", "Rutina de noche")
                .setParameter("calificacion", 4)
                .setFirstResult(0)
                .setMaxResults(5)
                .list();

        System.out.println("\nRESULTADO CONSULTA JPQL 3:");

        for (ResenaCliente resena : resenas) {
            System.out.println(resena);
        }

        session.close();
    }
}